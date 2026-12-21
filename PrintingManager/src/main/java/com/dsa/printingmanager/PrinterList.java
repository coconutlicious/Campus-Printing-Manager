package com.dsa.printingmanager;

public class PrinterList {

    // Reference to the first printer node
    private PrinterNode head = null;

    // Insert printer at the end of the linked list
    public boolean insertPrinter(PrinterNode printer) {

        // Validate printer node
        if (printer == null || printer.next != null) {
            return false;
        }

        // Validate printer information
        if (printer.printerID == null || printer.printerID.trim().isEmpty()
                || printer.printerName == null || printer.printerName.trim().isEmpty()
                || printer.location == null || printer.location.trim().isEmpty()
                || printer.bwRate <= 0 || printer.colourRate <= 0) {
            return false;
        }

        // Check duplicate printerID
        if (searchPrinter(printer.printerID) != null) {
            return false;
        }

        // Insert into an empty linked list
        if (head == null) {
            head = printer;
        } else {

            // Traverse to the last node
            PrinterNode current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = printer;
        }

        return true;
    }

    // Search printer using linear search
    public PrinterNode searchPrinter(String printerID) {

        PrinterNode current = head;

        while (current != null) {

            if (current.printerID.equalsIgnoreCase(printerID)) {
                return current;
            }

            current = current.next;
        }

        return null;
    }

    // Display all printers
    public void displayPrinters() {

        if (head == null) {
            System.out.println("No printers available.");
            return;
        }

        PrinterNode current = head;

        while (current != null) {
            current.display();
            current = current.next;
        }
    }
}
