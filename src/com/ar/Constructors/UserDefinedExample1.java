package com.ar.Constructors;

public class UserDefinedExample1 {
    String name;
    int age ;
    UserDefinedExample1(){
        name = "Paramesh";
        age = 27;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
}
 class Main{
    public static void main(String[] args) {
        UserDefinedExample ude = new UserDefinedExample();
        ude.display();

    }
}
