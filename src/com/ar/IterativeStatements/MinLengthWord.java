package com.ar.IterativeStatements;

public class MinLengthWord {
    public static void main(String[] args) {
        String[] arr = {"coffee", "water", "chai", "diet coke"};

        String minWord = arr[0];
        int index = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i].length() < minWord.length()) {
                minWord = arr[i];
                index = i;
            }
        }

        System.out.println("Value = " + minWord + ", Index = " + index);
    }
}
