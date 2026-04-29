package com.ar.Statements;

public class NestedSwitchExample {
    public static void main(String[] args) {

        int category = 2;
        int option = 3;

        switch (category) {
            case 1:
                System.out.println("Food Menu");

                switch (option) {
                    case 1:
                        System.out.println("Biryani");
                        break;
                    case 2:
                        System.out.println("Fried Rice");
                        break;
                    default:
                        System.out.println("Invalid Food Option");
                }
                break;

            case 2:
                System.out.println("Drinks Menu");

                switch (option) {
                    case 1:
                        System.out.println("Tea");
                        break;
                    case 2:
                        System.out.println("Coffee");
                        break;
                    default:
                        System.out.println("Invalid Drink Option");
                }
                break;

            default:
                System.out.println("Invalid Category");
        }
    }
}
