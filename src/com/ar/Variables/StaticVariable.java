package com.ar.Variables;
// A variable which decleard by using ststic keyword is called static variable
public class StaticVariable {
    static int i=10;
    static char ch='j';
    static boolean j = true;
    public static void main (String[] args){
        StaticVariable sv = new StaticVariable();
        System.out.println(sv.i);
        System.out.println(StaticVariable.i);
        System.out.println(ch);
        System.out.println(j);
    }

}
