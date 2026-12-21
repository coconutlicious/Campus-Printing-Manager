package com.dsa.printingmanager;

public class PrinterList {

    private PrinterNode head = null;

    public boolean insertPrinter(PrinterNode printer) {

        if (printer == null || printer.next != null) {
            return false;
        }

        if (printer.printerID == null || printer.printerID.trim().isEmpty()
                || printer.printerName == null || printer.printerName.trim().isEmpty()
                || printer.location == null || printer.location.trim().isEmpty()
                || printer.bwRate <= 0 || printer.colourRate <= 0) {
            return false;
        }

        if (searchPrinter(printer.printerID) != null) {
            return false;
        }

        if (head == null) {
            head = printer;
        } else {

            PrinterNode current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = printer;
        }

        return true;
    }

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
