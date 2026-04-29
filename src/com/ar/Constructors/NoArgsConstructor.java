package com.ar.Constructors;

public class NoArgsConstructor {

        int num1;
        int num2;

        // Creating no-args constructor
        NoArgsConstructor() {
            num1 = -1;
            num2 = -1;
        }

        public static void main(String[] args) {
            // no-args constructor will invoke
            NoArgsConstructor NAC = new NoArgsConstructor();

            // Printing the values
            System.out.println("num1 : " + NAC.num1);
            System.out.println("num2 : " + NAC.num2);
        }

}
