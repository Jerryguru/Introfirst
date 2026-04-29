package com.ar.Constructors;

class UserDefinedExample {
    String name;
    int age;

    UserDefinedExample() {
        name = "Paramesh";
        age = 27;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}

public class UserDefinedMain {
    public static void main(String[] args) {
        UserDefinedExample obj = new UserDefinedExample();
        obj.display();
    }
}