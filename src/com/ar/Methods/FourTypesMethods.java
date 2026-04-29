package com.ar.Methods;

public class FourTypesMethods {

    // 1️⃣ No Input, No Return
    public static void greet() {
        System.out.println("Hello, Welcome!");
    }

    // 2️⃣ With Input, No Return
    public static void displayNumber(int num) {
        System.out.println("Number is: " + num);
    }

    // 3️⃣ No Input, With Return
    public static int getFixedNumber() {
        return 100;
    }

    // 4️⃣ With Input, With Return
    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        // 1️⃣ Calling No Input, No Return
        greet();

        // 2️⃣ Calling With Input, No Return
        displayNumber(50);

        // 3️⃣ Calling No Input, With Return
        int value = getFixedNumber();
        System.out.println("Fixed Number: " + value);

        // 4️⃣ Calling With Input, With Return
        int sum = add(10, 20);
        System.out.println("Sum is: " + sum);
    }
}