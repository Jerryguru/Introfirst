package com.ar.Constructors;

public class ParameterizedConstructor {

        int num1;
        int num2;

        // Creating parameterized constructor
        ParameterizedConstructor(int a, int b) {
            num1 = a;
            num2 = b;
        }

        public static void main(String[] args) {
            // Creating two objects by passing the values
            // to initialize the attributes.
            // parameterized constructor will invoke
            ParameterizedConstructor PC = new ParameterizedConstructor(10, 20);
            ParameterizedConstructor PC1 = new ParameterizedConstructor(100, 200);

            // Printing the objects values
            System.out.println("PC");
            System.out.println("num1 : " + PC.num1);
            System.out.println("num2 : " + PC.num2);

            System.out.println("PC1");
            System.out.println("num1 : " + PC1.num1);
            System.out.println("num2 : " + PC1.num2);
        }
    }

