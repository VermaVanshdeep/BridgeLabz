package com.capgemini.training.practiceproblems;

import java.util.Scanner;

// Class to calculate Simple Interest
public class SimpleInterestCalculator {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take principal, rate, and time as input
        System.out.print("Enter Principal amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter Rate of interest: ");
        double rate = input.nextDouble();

        System.out.print("Enter Time (in years): ");
        double time = input.nextDouble();

        // Compute simple interest
        double simpleInterest = (principal * rate * time) / 100.0;

        // Display the result
        System.out.println("The Simple Interest is " + simpleInterest);

        // Close Scanner stream
        input.close();
    }
}

