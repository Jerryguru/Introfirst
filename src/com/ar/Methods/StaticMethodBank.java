package com.ar.Methods;

import com.sun.tools.javac.Main;

public class StaticMethodBank {//public → accessible from anywhere StaticMethodBank → class name
    static int currentBalance = 1000;
    //This is a class-level variable
    //
    //static → shared across all methods
    //int → data type
    //currentBalance → variable name
    //1000 → initial value
    public static void greetCustomer(){
        //method body
        //Method details:
        //
        //public → accessible anywhere
        //static → no object needed
        //void → no return value
        //greetCustomer → method name


        System.out.println("Hello ,Welcome to the banking Application");
        }
        //Static Method – deposit
    //int amount → parameter (input value)
        //Adds money to balance
        public  static void deposit(int amount){
            currentBalance=currentBalance + amount ;
            System.out.println("Amount is Deposited Successfully");
    }
    public static void withdrawal(int amount ){
        currentBalance=currentBalance - amount ;
        System.out.println("Amount is Withdrawn Successfully");
    }
    public  static int getCurrentBalance()
    { return  currentBalance;
    }
public static void main (String[]args){
    StaticMethodBank smb = new StaticMethodBank();
    greetCustomer ();
System.out.println("Current Balance is ;"+StaticMethodBank.currentBalance);
    StaticMethodBank.deposit(500);
    System.out.println("current BAlance is:"+StaticMethodBank.getCurrentBalance());
    withdrawal(300);
    System.out.println("current BAlance is:"+StaticMethodBank.getCurrentBalance());
        }

    }

