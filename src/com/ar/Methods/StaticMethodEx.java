package com.ar.Methods;
//Static Method without returning Type and Without Input Parameters:
public class StaticMethodEx {
    //public → accessible anywhere
    //static → no object needed
    //void → no return value
    //displayMessage() → no parameters
    public static void displaymessage(){
        //Method Body
        System.out.println("Welcome to java Programming");
    }
//main method
    public static void main(String[] args) {
        //calling method
        displaymessage();
        // using class name method
        StaticMethodEx.displaymessage();
        //by using new keyword
        StaticMethodEx sm = new StaticMethodEx();
        sm.displaymessage();

    }
}
