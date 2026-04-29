package com.ar.Variables;
// A variable which is declare inside the class and outside of the method is called instance variable or non-static variable.
public class InstanceVariable {
    int i =13018;
    boolean b= false;
    char ch = 'j';
    public static void main(String[] args) {
        InstanceVariable iv = new InstanceVariable();
        System.out.println(iv.i);
        System.out.println(iv.b);
System.out.println(iv.ch);
    }
}
