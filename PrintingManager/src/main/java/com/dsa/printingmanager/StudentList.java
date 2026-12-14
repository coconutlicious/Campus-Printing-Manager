package com.dsa.printingmanager;

public class StudentList {

    // Reference to the first student node
    private StudentNode head = null;

    // Insert student at the end of the linked list
    public boolean insertStudent(StudentNode student) {

        // Validate student node
        if (student == null || student.next != null) {
            return false;
        }

        // Validate student information
        if (student.studentID == null || student.studentID.trim().isEmpty()
                || student.studentName == null || student.studentName.trim().isEmpty()
                || student.email == null || student.email.trim().isEmpty()
                || student.phoneNo == null || student.phoneNo.trim().isEmpty()
                || student.course == null || student.course.trim().isEmpty()) {
            return false;
        }

        // Check duplicate student ID
        if (searchStudent(student.studentID) != null) {
            return false;
        }

        // Insert into an empty linked list
        if (head == null) {
            head = student;
        } else {

            // Traverse to the last node
            StudentNode current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = student;
        }

        return true;
    }

    // Display all registered students
    public void displayStudents() {

        if (head == null) {
            System.out.println("No students registered.");
            return;
        }

        StudentNode current = head;

        while (current != null) {
            current.display();
            current = current.next;
        }
    }

    // Search student using linear search
    public StudentNode searchStudent(String id) {

        StudentNode current = head;

        while (current != null) {

            if (current.studentID.equals(id)) {
                return current;
            }

            current = current.next;
        }

        return null;
    }

    // Update existing student information
    public boolean updateStudent(String id, String name,
                                 String email, String phoneNo,
                                 String course) {

        StudentNode current = searchStudent(id);

        // Check if student exists
        if (current == null) {
            return false;
        }

        // Validate new student information
        if (name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || phoneNo == null || phoneNo.trim().isEmpty()
                || course == null || course.trim().isEmpty()) {
            return false;
        }

        // Modify student information
        current.studentName = name;
        current.email = email;
        current.phoneNo = phoneNo;
        current.course = course;

        return true;
    }

    // Delete student from the linked list
    public boolean deleteStudent(String id) {

        // Check if the linked list is empty
        if (head == null) {
            return false;
        }

        // Delete the first student
        if (head.studentID.equals(id)) {
            StudentNode temp = head;
            head = head.next;
            temp.next = null;
            return true;
        }

        // Search for the student to be deleted
        StudentNode previous = head;
        StudentNode current = head.next;

        while (current != null) {

            if (current.studentID.equals(id)) {
                previous.next = current.next;
                current.next = null;
                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    // Count the total number of registered students
    public int countStudents() {

        int count = 0;
        StudentNode current = head;

        while (current != null) {
            count++;
            current = current.next;
        }

        return count;
    }
}
