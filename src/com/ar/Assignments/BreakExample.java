package com.ar.Assignments;

public class BreakExample {
    public static void main(String[] args) {
        int arr[] = {-2, -5, 7, 9};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                System.out.println(arr[i] + " is Positive");
                break;   // stops loop here
            }
        }
    }
}
