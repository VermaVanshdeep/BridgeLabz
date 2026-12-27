package com.capgemini.training.practiceproblems;

import java.util.Scanner;

// Class to calculate base raised to the power of exponent without loops
public class PowerCalculator {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take base and exponent as input
        System.out.print("Enter the base: ");
        double base = input.nextDouble();

        System.out.print("Enter the exponent: ");
        double exponent = input.nextDouble();

        // Compute power using Math.pow
        double result = Math.pow(base, exponent);

        // Display the result
        System.out.println(base + " raised to the power " + exponent + " is " + result);

        // Close Scanner stream
        input.close();
    }
}

