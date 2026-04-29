package com.ar.Statements;

import java.util.Scanner;

public class EvenOddSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        switch (num % 2) {
            case 0:
                System.out.println("Given number is Even");
                break;

            case 1:
            case -1:   // handles negative odd numbers also
                System.out.println("Given number is Odd");
                break;

            default:
                System.out.println("Invalid input");
        }

        sc.close();
    }
}
