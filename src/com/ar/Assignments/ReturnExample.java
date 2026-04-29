package com.ar.Assignments;

public class ReturnExample {
    static void checkNumber(int num) {
        if (num > 0) {
            System.out.println(num + " is Positive");
            return;   // exits method
        }
        System.out.println(num + " is Not Positive");
    }

    public static void main(String[] args) {
        checkNumber(10);
        checkNumber(-4);
    }
}
