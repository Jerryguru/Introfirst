package com.ar.Assignments;

public class CheckNumberStatus {
    static void checkNumber(int num) {

        if (num > 0) {
            System.out.println(num + " is Positive");
        } else {
            System.out.println(num + " is Not Positive");
        }
    }

    public static void main(String[] args) {
        checkNumber(25);
        checkNumber(-10);
        checkNumber(0);
    }
}
