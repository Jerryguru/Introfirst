package com.ar.Statements;

public class SwitchStatements3 {
    public static void main(String[] args) {
        //Switch with String
        String browser = "chrome";

        switch (browser) {
            case "chrome":
                System.out.println("Launching Chrome");
                break;
            case "firefox":
                System.out.println("Launching Firefox");
                break;
            default:
                System.out.println("Browser not supported");
        }
    }
}
