/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dsa.printingmanager;

public class HistoryStack {
    private PrintJobNode top;

    // Constructor
    public HistoryStack() {
        this.top = null;
    }

    // Check if the stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    // Push a completed print job onto the top of the stack
    public void push(PrintJobNode job) {
        if (job == null) {
            return;
        }

        job.next = top;
        top = job;
    }

    // Pop and return the most recent print job from the stack
    public PrintJobNode pop() {
        if (isEmpty()) {
            System.out.println("Print history is empty.");
            return null;
        }

        PrintJobNode temp = top;
        top = top.next;
        temp.next = null; // Detach popped node
        return temp;
    }

    // Display all print jobs in the history stack (latest first)
    public void displayHistory() {
        if (isEmpty()) {
            System.out.println("No print history available.");
            return;
        }

        PrintJobNode current = top;
        while (current != null) {
            current.display();
            current = current.next;
        }
    }
}
