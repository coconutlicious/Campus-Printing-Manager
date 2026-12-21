/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dsa.printingmanager;

public class JobQueue {
    private PrintJobNode front;
    private PrintJobNode rear;

    // Constructor
    public JobQueue() {
        this.front = null;
        this.rear = null;
    }

    // Check if the queue is empty
    public boolean isEmpty() {
        return front == null;
    }

    // Add a print job to the rear of the queue (Enqueue)
    public void enqueue(PrintJobNode job) {
        if (job == null) {
            return;
        }

        job.next = null; // Ensure it doesn't carry over old links

        if (isEmpty()) {
            front = job;
            rear = job;
        } else {
            rear.next = job;
            rear = job;
        }
    }

    // Remove and return the print job at the front of the queue (Dequeue)
    public PrintJobNode dequeue() {
        if (isEmpty()) {
            System.out.println("Job queue is empty.");
            return null;
        }

        PrintJobNode temp = front;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        temp.next = null; // Detach removed node
        return temp;
    }

    // Display all print jobs currently in the queue
    public void displayQueue() {
        if (isEmpty()) {
            System.out.println("No print jobs in the queue.");
            return;
        }

        PrintJobNode current = front;
        while (current != null) {
            current.display();
            current = current.next;
        }
    }

    // Convert queue to an array for searching and sorting
    public PrintJobNode[] toArray() {
        int count = 0;
        PrintJobNode current = front;

        while (current != null) {
            count++;
            current = current.next;
        }

        PrintJobNode[] jobArray = new PrintJobNode[count];
        current = front;
        int index = 0;

        while (current != null) {
            jobArray[index] = current;
            index++;
            current = current.next;
        }

        return jobArray;
    }
}