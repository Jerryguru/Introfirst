package com.ar.Methods;

public class MethodPractices {
    //1) Create static Method with Single input parameter and return Type and take as DataType as Char.
    // char input-> char return
    public static char getNextChar(char ch){
        return(char)(ch+1);
    }
    //2) Create static Method with Single input parameter and return Type and take as DataType as Double.
    //Double input ->double return
    public static double square (double num){
        return num*num;
    }
    //3) Create static Method with Single input parameter and single return Type and take as DataType as String.
    //string input string return
    public static String toUpperCaseString(String str){
        return str.toUpperCase();
    }
    //4) Create static Method with Two input parameter and return Type and take as DataType as float.

   //two float inputs → float return
    public static float addFloats(float a, float b) {
    return a + b;
}
        public static void main(String[] args) {

            // 1️⃣ char
            char chResult = getNextChar('A');
            System.out.println("Next Char: " + chResult);

            // 2️⃣ double
            double doubleResult = square(5.5);
            System.out.println("Square: " + doubleResult);

            // 3️⃣ String
            String strResult = toUpperCaseString("java");
            System.out.println("Uppercase: " + strResult);

            // 4️⃣ float
            float floatResult = addFloats(10.5f, 20.5f);
            System.out.println("Sum of floats: " + floatResult);
        }
    }