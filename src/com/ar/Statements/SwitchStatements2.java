package com.ar.Statements;

public class SwitchStatements2 {
    public static void main(String[] args) {
        int num = 2;
//Switch WITHOUT break (Fall-through)
        switch (num) {
            case 1:
            case 2:
            case 3:
                System.out.println("Valid number");
                break;
            default:
                System.out.println("Invalid");
        }
    }
}
