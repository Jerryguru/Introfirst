package com.ar.Assignments;

public class ContinueExample {
    public static void main(String[] args) {
        int arr[] = {-3, 5, -1, 8};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                continue;   // skip negative numbers
            }
            System.out.println(arr[i] + " is Positive");
        }
    }
}
