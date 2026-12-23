package com.dsa.printingmanager;

import java.util.Scanner;

public class PrintingManager {

    private static StudentList students = new StudentList();
    private static PrinterList printers = new PrinterList();
    private static JobQueue jobs = new JobQueue();
    private static HistoryStack history = new HistoryStack();
    private static Scanner scanner = new Scanner(System.in);

    // Used to create job IDs
    private static int jobCounter = 1;

    public static void main(String[] args) {

        loadSampleData();
        mainMenu();
    }

    // MAIN MENU
    public static void mainMenu() {

        int choice;

        do {
            System.out.println("\n==============================================");
            System.out.println("      CAMPUS PRINTING JOB QUEUE MANAGER");
            System.out.println("==============================================");
            System.out.println(" 1. Student Management");
            System.out.println(" 2. Printer Management");
            System.out.println(" 3. Submit Print Job            (Enqueue)");
            System.out.println(" 4. Process Next Print Job      (Dequeue + Push)");
            System.out.println(" 5. View Print Queue");
            System.out.println(" 6. View Print History          (Stack)");
            System.out.println(" 7. Reprint Last Job            (Pop)");
            System.out.println(" 8. Search");
            System.out.println(" 9. Sort Print Jobs");
            System.out.println(" 0. Exit");
            System.out.println("==============================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    studentMenu();
                    break;
                case 2:
                    printerMenu();
                    break;
                case 3:
                    submitJob();
                    break;
                case 4:
                    processJob();
                    break;
                case 5:
                    viewQueue();
                    break;
                case 6:
                    viewHistory();
                    break;
                case 7:
                    reprintLastJob();
                    break;
                case 8:
                    searchMenu();
                    break;
                case 9:
                    sortMenu();
                    break;
                case 0:
                    System.out.println("\nThank you for using the Campus Printing Job Queue Manager. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 0 to 9.");
            }

        } while (choice != 0);
    }

    // STUDENT MANAGEMENT (Linked List)
    public static void studentMenu() {

        System.out.println("\n---------- STUDENT MANAGEMENT ----------");
        System.out.println(" 1. Register New Student      (Insert)");
        System.out.println(" 2. Update Student Details    (Update)");
        System.out.println(" 3. Delete Student            (Delete)");
        System.out.println(" 4. View All Students");
        System.out.println(" 0. Back to Main Menu");

        int choice = readInt("Enter your choice: ");

        switch (choice) {
            case 1:
                registerStudent();
                break;
            case 2:
                updateStudent();
                break;
            case 3:
                deleteStudent();
                break;
            case 4:
                System.out.println("\n-- Registered Students (" + students.countStudents() + ") --");
                students.displayStudents();
                break;
            case 0:
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    public static void registerStudent() {

        System.out.println("\n-- Register New Student --");
        String id = readLine("Student ID   : ");
        String name = readLine("Name         : ");
        String email = readLine("Email        : ");
        String phoneNo = readLine("Phone Number : ");
        String course = readLine("Course       : ");

        StudentNode student = new StudentNode(id, name, email, phoneNo, course);

        if (students.insertStudent(student)) {
            System.out.println("Student " + name + " registered successfully.");
        } else {
            System.out.println("Registration failed. Fields cannot be empty and the Student ID must be unique.");
        }
    }

    public static void updateStudent() {

        System.out.println("\n-- Update Student Details --");
        String id = readLine("Enter Student ID: ");
        StudentNode student = students.searchStudent(id);

        if (student == null) {
            System.out.println("Student " + id + " not found.");
            return;
        }

        System.out.println("Press Enter to keep the current value.");
        String name = readOrKeep("Name", student.studentName);
        String email = readOrKeep("Email", student.email);
        String phoneNo = readOrKeep("Phone Number", student.phoneNo);
        String course = readOrKeep("Course", student.course);

        if (students.updateStudent(id, name, email, phoneNo, course)) {
            System.out.println("Student " + id + " updated successfully.");
        } else {
            System.out.println("Update failed.");
        }
    }

    public static void deleteStudent() {

        System.out.println("\n-- Delete Student --");
        String id = readLine("Enter Student ID: ");

        // A student with jobs still waiting in the queue cannot be deleted
        if (hasPendingJobs(id)) {
            System.out.println("Cannot delete. This student still has print jobs in the queue.");
            return;
        }

        if (students.deleteStudent(id)) {
            System.out.println("Student " + id + " deleted successfully.");
        } else {
            System.out.println("Student " + id + " not found.");
        }
    }

    // Checks whether any job in the queue belongs to this student
    private static boolean hasPendingJobs(String studentID) {

        PrintJobNode[] pending = jobs.toArray();

        for (int i = 0; i < pending.length; i++) {
            if (pending[i].student.studentID.equals(studentID)) {
                return true;
            }
        }

        return false;
    }

    // PRINTER MANAGEMENT (Linked List)
    public static void printerMenu() {

        System.out.println("\n---------- PRINTER MANAGEMENT ----------");
        System.out.println(" 1. Add New Printer");
        System.out.println(" 2. View All Printers");
        System.out.println(" 0. Back to Main Menu");

        int choice = readInt("Enter your choice: ");

        switch (choice) {
            case 1:
                addPrinter();
                break;
            case 2:
                System.out.println("\n-- Campus Printers --");
                printers.displayPrinters();
                break;
            case 0:
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    public static void addPrinter() {

        System.out.println("\n-- Add New Printer --");
        String id = readLine("Printer ID          : ");
        String name = readLine("Printer Name        : ");
        String location = readLine("Location            : ");
        double bwRate = readDouble("B/W Rate per page   : RM");
        double colourRate = readDouble("Colour Rate per page: RM");

        PrinterNode printer = new PrinterNode(id, name, location, bwRate, colourRate);

        if (printers.insertPrinter(printer)) {
            System.out.println("Printer " + name + " added successfully.");
        } else {
            System.out.println("Failed to add printer. Fields cannot be empty, rates must be more than 0 and the Printer ID must be unique.");
        }
    }

    // QUEUE: SUBMIT, PROCESS AND VIEW JOBS

    // Creates a new print job and adds it to the rear of the queue (ENQUEUE)
    public static void submitJob() {

        System.out.println("\n-- Submit Print Job --");

        String studentID = readLine("Student ID : ");
        StudentNode student = students.searchStudent(studentID);

        if (student == null) {
            System.out.println("Student not found. Please register the student first.");
            return;
        }

        printers.displayPrinters();
        String printerID = readLine("Printer ID : ");
        PrinterNode printer = printers.searchPrinter(printerID);

        if (printer == null) {
            System.out.println("Printer not found.");
            return;
        }

        String fileName = readLine("File Name  : ");
        if (fileName.isEmpty()) {
            System.out.println("File name cannot be empty.");
            return;
        }

        int pages = readPositiveInt("Number of Pages  : ");
        int copies = readPositiveInt("Number of Copies : ");
        String printType = readPrintType();

        String jobID = String.format("J%03d", jobCounter++);
        PrintJobNode job = new PrintJobNode(jobID, student, printer, fileName, pages, copies, printType);

        jobs.enqueue(job);

        System.out.printf("Job %s submitted. Total cost: RM%.2f. Added to the print queue.%n",
                jobID, job.calculateCost());
    }

    // Takes the job at the front of the queue (DEQUEUE),
    // prints it, then saves it in the history stack (PUSH)
    public static void processJob() {

        if (jobs.isEmpty()) {
            System.out.println("The print queue is empty. Nothing to process.");
            return;
        }

        PrintJobNode job = jobs.dequeue();
        job.next = null;            // detach from the queue before pushing
        history.push(job);

        System.out.println("Printed job " + job.jobID + " (" + job.fileName + ") for "
                + job.student.studentName + " on " + job.printer.printerName + ".");
    }

    public static void viewQueue() {

        System.out.println("\n-- Print Queue (front to rear) --");

        if (jobs.isEmpty()) {
            System.out.println("The print queue is empty.");
        } else {
            jobs.displayQueue();
        }
    }

    // STACK: HISTORY AND REPRINT
    public static void viewHistory() {

        System.out.println("\n-- Print History (most recent first) --");

        if (history.isEmpty()) {
            System.out.println("No jobs have been printed yet.");
        } else {
            history.displayHistory();
        }
    }

    // Removes the most recently printed job (POP)
    // and sends it back to the queue to be printed again
    public static void reprintLastJob() {

        if (history.isEmpty()) {
            System.out.println("No printed jobs to reprint.");
            return;
        }

        PrintJobNode job = history.pop();
        job.next = null;            // detach from the stack before enqueuing
        jobs.enqueue(job);

        System.out.println("Job " + job.jobID + " (" + job.fileName
                + ") was sent back to the print queue for reprinting.");
    }

    // SEARCHING
    public static void searchMenu() {

        System.out.println("\n---------------- SEARCH ----------------");
        System.out.println(" 1. Search Print Job by Job ID");
        System.out.println(" 2. Search Student by Student ID");
        System.out.println(" 3. Search Printer by Printer ID");
        System.out.println(" 0. Back to Main Menu");

        int choice = readInt("Enter your choice: ");

        switch (choice) {
            case 1: {
                String id = readLine("Enter Job ID (e.g. J001): ");
                PrintJobNode job = SearchSort.searchJob(jobs.toArray(), id);

                if (job == null) {
                    System.out.println("Job " + id + " not found in the print queue.");
                } else {
                    System.out.println("Job found:");
                    job.display();
                }
                break;
            }
            case 2: {
                String id = readLine("Enter Student ID: ");
                StudentNode student = students.searchStudent(id);

                if (student == null) {
                    System.out.println("Student " + id + " not found.");
                } else {
                    System.out.println("Student found:");
                    student.display();
                }
                break;
            }
            case 3: {
                String id = readLine("Enter Printer ID: ");
                PrinterNode printer = printers.searchPrinter(id);

                if (printer == null) {
                    System.out.println("Printer " + id + " not found.");
                } else {
                    System.out.println("Printer found:");
                    printer.display();
                }
                break;
            }
            case 0:
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    // SORTING
    public static void sortMenu() {

        if (jobs.isEmpty()) {
            System.out.println("The print queue is empty. Nothing to sort.");
            return;
        }

        System.out.println("\n----------- SORT PRINT JOBS -----------");
        System.out.println(" 1. By Number of Pages");
        System.out.println(" 2. By Total Cost");
        System.out.println(" 3. By File Name");
        System.out.println(" 4. By Student Name");
        System.out.println(" 0. Back to Main Menu");

        int choice = readInt("Choose a category: ");

        if (choice == 0) {
            return;
        }
        if (choice < 1 || choice > 4) {
            System.out.println("Invalid choice.");
            return;
        }

        // Sort a COPY of the queue, so the real queue order stays first come, first served
        PrintJobNode[] sorted = jobs.toArray();
        SearchSort.bubbleSort(sorted, choice);

        String[] categories = {"", "Number of Pages", "Total Cost", "File Name", "Student Name"};
        System.out.println("\n-- Print Jobs sorted by " + categories[choice] + " (ascending) --");
        SearchSort.displayJobs(sorted);
    }

    private static void loadSampleData() {

        StudentNode s1 = new StudentNode("S001", "Alysa", "RC25252@adab.umpsa.edu.my", "01190670000", "DRC");
        StudentNode s2 = new StudentNode("S002", "Hayyul", "RC25197@adab.umpsa.edu.my", "0198765432", "DRC");
        StudentNode s3 = new StudentNode("S003", "Tengku", "RC25320@adab.umpsa.edu.my", "0171122334", "DRC");
        students.insertStudent(s1);
        students.insertStudent(s2);
        students.insertStudent(s3);

        PrinterNode p1 = new PrinterNode("P01", "Library Printer", "Library Level 1", 0.10, 0.50);
        PrinterNode p2 = new PrinterNode("P02", "Lab Printer", "Computer Lab 2", 0.15, 0.60);
        printers.insertPrinter(p1);
        printers.insertPrinter(p2);

        jobs.enqueue(new PrintJobNode(String.format("J%03d", jobCounter++), s1, p1, "report.pdf", 5, 2, "B/W"));
        jobs.enqueue(new PrintJobNode(String.format("J%03d", jobCounter++), s2, p2, "poster.pdf", 1, 3, "Colour"));
        jobs.enqueue(new PrintJobNode(String.format("J%03d", jobCounter++), s3, p1, "notes.pdf", 20, 1, "B/W"));
    }

    // Read a whole line of text
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // Read a whole number, asks again if the input is not a number
    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    // Read a whole number that is more than 0
    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("The value must be more than 0.");
        }
    }

    // Read a decimal number, asks again if the input is not a number
    private static double readDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number (e.g. 0.10).");
            }
        }
    }

    // Ask the user to choose B/W or Colour
    private static String readPrintType() {
        while (true) {
            int choice = readInt("Print Type (1 = B/W, 2 = Colour): ");
            if (choice == 1) {
                return "B/W";
            }
            if (choice == 2) {
                return "Colour";
            }
            System.out.println("Please enter 1 or 2.");
        }
    }

    // Show the current value, keeps it if the user just presses Enter
    private static String readOrKeep(String label, String current) {
        String input = readLine(label + " [" + current + "]: ");
        return input.isEmpty() ? current : input;
    }
}