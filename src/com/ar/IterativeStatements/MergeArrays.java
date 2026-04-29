package com.ar.IterativeStatements;

public class MergeArrays {
    public static void main(String[] args) {
        String[] arr1 = {"chai", "coffee"};
        String[] arr2 = {"milk", "water", "coke"};

        String[] result = new String[arr1.length + arr2.length];

        for (int i = 0; i < arr1.length; i++) {
            result[i] = arr1[i];
        }

        for (int i = 0; i < arr2.length; i++) {
            result[arr1.length + i] = arr2[i];
        }

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
