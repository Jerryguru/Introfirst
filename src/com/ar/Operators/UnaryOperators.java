package com.ar.Operators;

import java.sql.SQLOutput;

public class UnaryOperators {
    public static void main(String[] args) {
int x = 10;
//boolen status = true;
// 1. Unary Plus and Minus
        System.out.println("Unary Plus: " +(+x));
        System.out.println("Unary Minus: " +(-x));
//2. Increment (++)
        System.out.println("Post-Increment:" +(x++));//prints 10, then x become 11
        System.out.println("Pre-Increment:" +(++x));//x becomes 12, then prints 12
// 3. Decrement(--)
        System.out.println("Post-decrement:" +(x--));//Print 12 , then x becomes 11
        System.out.println("Pre-decrement:" +(--x));// x becomes 10, then prints 10


    }
}
