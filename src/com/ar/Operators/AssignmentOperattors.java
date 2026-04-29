package com.ar.Operators;

public class AssignmentOperattors {
    public static void main(String args[]) {
        int a = 10;
        int b = 20;
        int c = 0;
//Arithmetic Compound Assignment
        c = a + b;
        System.out.println("c = a + b = " + c);

        c += a;
        System.out.println("c += a  = " + c);

        c -= a;
        System.out.println("c -= a = " + c);

        c *= a;
        System.out.println("c *= a = " + c);
        c /= a;
        System.out.println("c /= a = " + c);

        c = 15;
        c %= a;
        System.out.println("c %= a  = " + c);
//Bitwise Compound Assignment
        /*&=  → Bitwise AND and Assign
|=  → Bitwise OR and Assign
^=  → Bitwise XOR and Assign*/
        c = 15;
        c &= a;
        System.out.println("c &= a  = " + c);

        c = 15;
        c ^= a;
        System.out.println("c ^= a   = " + c);

        c = 15;
        c |= a;
        System.out.println("c |= a   = " + c);
        //Shift Operators with Assignment
        /*<<= → Left Shift and Assign
>>= → Right Shift and Assign*/
        c <<= 2;
        System.out.println("c <<= 2 = " + c);

        c = 15;
        c >>= 2;
        System.out.println("c >>= 2 = " + c);
    }
}
