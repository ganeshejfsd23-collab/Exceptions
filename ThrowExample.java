package com.company.exceptions;

public class ThrowExample {
    // Method to check age
    static void checkAge(int age) {
        if (age < 18) {
            // Throwing an exception if age is less than 18
            throw new ArithmeticException("Access denied - You must be at least 18 years old.");
        } else {
            System.out.println("Access granted - You are old enough!");
        }
    }

    public static void main(String[] args) {
        // Example 1: age less than 18
        try {
            checkAge(15);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // Example 2: age greater than 18
        checkAge(20);
    }
}