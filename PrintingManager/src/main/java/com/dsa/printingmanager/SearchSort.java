package com.dsa.printingmanager;

public class SearchSort {
    
    public static final int BY_PAGES = 1;
    public static final int BY_COST = 2;
    public static final int BY_FILE_NAME =3;
    public static final int BY_STUDENT_NAME = 4;
    
    // Searching - Linear Search
    
    public static PrintJobNode searchJob(PrintJobNode[] jobs, String id){
        
        // Validate input
        if (jobs == null || id == null || id.trim().isEmpty()){
            return null;
        }
        for (int i=0; i < jobs.length; i++){
            
            if (jobs[i].jobID.equalsIgnoreCase(id.trim())){
                return jobs[i];
            }
        }
        return null;
    }

    // Sorting - Bubble Sort
    
    public static void bubbleSort(PrintJobNode[] jobs, int category) {

        // Validate input
        if (jobs == null || jobs.length < 2) {
            return;
        }

        int n = jobs.length;

        for (int pass = 0; pass < n - 1; pass++) {

            boolean swapped = false;

            for (int i = 0; i < n - 1 - pass; i++) {

                if (compare(jobs[i], jobs[i + 1], category) > 0) {

                    // Swap the two jobs
                    PrintJobNode temp = jobs[i];
                    jobs[i] = jobs[i + 1];
                    jobs[i + 1] = temp;

                    swapped = true;
                }
            }

            // No swaps in this pass means the array is already sorted
            if (!swapped) {
                break;
            }
        }
    }
    
    private static int compare(PrintJobNode a, PrintJobNode b, int category) {

        switch (category) {
            case BY_PAGES:
                return Integer.compare(a.pages, b.pages);
            case BY_COST:
                return Double.compare(a.totalCost, b.totalCost);
            case BY_FILE_NAME:
                return a.fileName.compareToIgnoreCase(b.fileName);
            case BY_STUDENT_NAME:
                return a.student.studentName.compareToIgnoreCase(b.student.studentName);
            default:
                return 0;
        }
    }
    
    // Display
    public static void displayJobs(PrintJobNode[] jobs) {

        if (jobs == null || jobs.length == 0) {
            System.out.println("No print jobs to display.");
            return;
        }

        for (int i = 0; i < jobs.length; i++) {
            jobs[i].display();
        }
    }
}
