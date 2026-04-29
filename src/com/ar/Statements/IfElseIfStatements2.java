package com.ar.Statements;

public class IfElseIfStatements2 {
    public static void main(String[] args) {
    int marks = 55;

    if (marks < 0 || marks > 100) {
        System.out.println("Invalid Marks");
    } else if (marks > 85) {
        System.out.println("Distinction");
    } else if (marks >= 60) {
        System.out.println("First Class");
    } else if (marks >= 50) {
        System.out.println("Second Class");
    } else {
        System.out.println("Fail");
    }
}
}
