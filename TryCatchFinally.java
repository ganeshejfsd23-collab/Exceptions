package com.company.exceptions;

public class TryCatchFinally {
    public static void main(String[] args) {
        try {
            // Risky code that may throw an exception
            int[] numbers = {10, 20, 30};
            System.out.println("Accessing an element at index 5...");
            System.out.println(numbers[5]); // This will throw ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            // Handling the exception
            System.out.println("Caught Exception: " + e.getMessage());
        } finally {
            // Code that always runs, whether exception occurs or not
            System.out.println("Finally block executed: Cleaning up resources.");
        }

        System.out.println("Program continues after try-catch-finally.");
    }
}
