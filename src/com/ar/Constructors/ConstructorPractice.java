package com.ar.Constructors;
//Default Constructor
public class ConstructorPractice {
    int num1;
    int num2;

    public static void main(String[] args) {
        // We didn't created any structure
        // a default constructor will invoke here
        ConstructorPractice CP = new ConstructorPractice();

        // Printing the values
        System.out.println("num1 : " + CP.num1);
        System.out.println("num2 : " + CP.num2);
    }
}

