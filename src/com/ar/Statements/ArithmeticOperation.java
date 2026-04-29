package com.ar.Statements;

public class ArithmeticOperation {
    public static void main(String[] args) {
        int num1 = 45;
        int num2 = 50;
        char operator = '+';   // operation

        switch(operator) {
            case '+':
                System.out.println("Result: " + (num1 + num2));
                break;

            case '-':
                System.out.println("Result: " + (num1 - num2));
                break;

            case '*':
                System.out.println("Result: " + (num1 * num2));
                break;

            case '/':
                System.out.println("Result: " + (num1 / num2));
                break;

            default:
                System.out.println("Invalid Operator");
        }
    }

}
