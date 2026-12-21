package com.dsa.printingmanager;

public class PrinterNode {
    
    //Printer information
    String printerID;
    String printerName;
    String location;
    double bwRate;
    double colourRate;
    
    //Reference to next printer node
    PrinterNode next;
    
    //Constructor
    public PrinterNode(String printerID, String printerName, String location, double bwRate, double colourRate){
        this.printerID = printerID;
        this.printerName = printerName;
        this.location = location;
        this.bwRate = bwRate;
        this.colourRate = colourRate;
        this.next = null;
    }
    
    //Display printer information
    public void display() {
        System.out.println("Printer ID   : " + printerID);
        System.out.println("Printer Name : " + printerName);
        System.out.println("Location     : " + location);
        System.out.println("BW Rate      : " + bwRate);
        System.out.println("Colour Rate  : " + colourRate);
        System.out.println("--------------------------------");
    }
}
