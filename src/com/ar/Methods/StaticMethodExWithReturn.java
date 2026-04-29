package com.ar.Methods;

public class StaticMethodExWithReturn {
//// Static method with input and return type
    public static int add(int a , int b ){
        return a + b;
    }

    public static void main(String[] args) {
        int result = add(20,10);
        System.out.println("sum is:"+ result);
    }
}
