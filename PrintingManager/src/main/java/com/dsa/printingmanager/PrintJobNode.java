package com.dsa.printingmanager;

public class PrintJobNode {
    // Print job information
    String jobID;
    StudentNode student;
    PrinterNode printer;
    String fileName;
    int pages;
    int copies;
    String printType; // e.g., "BW" or "Colour"
    double totalCost;

    // Reference to the next print job node
    PrintJobNode next;

    // Constructor
    public PrintJobNode(String jobID, StudentNode student, PrinterNode printer,
                        String fileName, int pages, int copies, String printType) {
        this.jobID = jobID;
        this.student = student;
        this.printer = printer;
        this.fileName = fileName;
        this.pages = pages;
        this.copies = copies;
        this.printType = printType;
        this.totalCost = calculateCost();
        this.next = null;
    }

    // Calculate total printing cost
    public double calculateCost() {
        if (printer == null || printType == null) {
            return 0.0;
        }

        double rate;
        if (printType.equalsIgnoreCase("Colour") || printType.equalsIgnoreCase("Color")) {
            rate = printer.colourRate;
        } else {
            rate = printer.bwRate;
        }

        return pages * copies * rate;
    }

    // Display print job information
    public void display() {
        System.out.println("Job ID       : " + jobID);
        System.out.println("Student      : " + (student != null ? student.studentName + " (" + student.studentID + ")" : "N/A"));
        System.out.println("Printer      : " + (printer != null ? printer.printerName + " (" + printer.printerID + ")" : "N/A"));
        System.out.println("File Name    : " + fileName);
        System.out.println("Pages        : " + pages);
        System.out.println("Copies       : " + copies);
        System.out.println("Print Type   : " + printType);
        System.out.printf("Total Cost   : RM %.2f%n", totalCost);
        System.out.println("------------------------------------");
    }
}
