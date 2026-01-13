package com.bridgingproject;

public class Main {
    // Added 'public' and 'String[] args' so the program can actually run
    public static void main(String[] args) {

        System.out.println("Hello World");

        for (int i = 1; i <= 5; i++) {
            // Changed IO.println to System.out.println (unless you have a special IO class)
            System.out.println("i = " + i);
        }
    }
}