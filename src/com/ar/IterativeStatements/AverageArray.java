package com.ar.IterativeStatements;

public class AverageArray {
    public static void main(String[] args) {
        int[] arr = {2, 5, 3, 9, 6};
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        double avg = (double) sum / arr.length;
        System.out.println("Average = " + avg);
    }
}
