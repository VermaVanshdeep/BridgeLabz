package com.capgemini.training.practiceproblems;

import java.util.Scanner;

// Class to add two numbers entered by the user
public class AddTwoNumbers {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take two numbers as input
        System.out.print("Enter first number: ");
        double firstNumber = input.nextDouble();

        System.out.print("Enter second number: ");
        double secondNumber = input.nextDouble();

        // Compute the sum
        double sum = firstNumber + secondNumber;

        // Display the result
        System.out.println("The sum of " + firstNumber + " and " + secondNumber + " is " + sum);

        // Close Scanner stream
        input.close();
    }
}
