package com.dsa.printingmanager;

public class StudentNode {

    // Student information
    String studentID;
    String studentName;
    String email;
    String phoneNo;
    String course;

    // Reference to the next student node
    StudentNode next;

    // Constructor
    public StudentNode(String studentID, String studentName, String email, String phoneNo, String course) {

        this.studentID = studentID;
        this.studentName = studentName;
        this.email = email;
        this.phoneNo = phoneNo;
        this.course = course;
        this.next = null;
    }

    // Display student information
    public void display() {
        System.out.println("Student ID   : " + studentID);
        System.out.println("Student Name : " + studentName);
        System.out.println("Email        : " + email);
        System.out.println("Phone No     : " + phoneNo);
        System.out.println("Course       : " + course);
        System.out.println("--------------------------------");
    }
}