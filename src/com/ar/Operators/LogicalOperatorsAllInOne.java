package com.ar.Operators;

public class LogicalOperatorsAllInOne {
    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        // AND (&&)
        if (a < b && a > 5) {
            System.out.println("AND condition is TRUE");
        }

        // OR (||)
        if (a > b || b > 15) {
            System.out.println("OR condition is TRUE");
        }

        // NOT (!)
        if (!(a > b)) {
            System.out.println("NOT condition is TRUE");
        }
    }
}