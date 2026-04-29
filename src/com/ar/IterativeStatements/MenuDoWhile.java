package com.ar.IterativeStatements;



public class MenuDoWhile {

        public static void main(String[] args) {
            int num = 1234;
            int sum = 0;

            do {
                int digit = num % 10;   // get last digit
                sum += digit;           // add to sum
                num /= 10;              // remove last digit
            } while (num != 0);

            System.out.println("Sum = " + sum);
        }
}
