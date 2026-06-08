package com.string;

public class RevString {

    public static void main(String[] args) {
        String orgString = "DKTE";
        String revString = " ";
        int n = orgString.length() - 1;
        
        for (int i = n; i >= 0; i--) {
            revString += orgString.charAt(i);
        }

        System.out.println("Original String: " + orgString);
        System.out.println("Reversed String: " + revString);
    }
}
