package com.capgemini.training.practiceproblems;

import java.util.Scanner;

// Class to calculate the average of three numbers
public class AverageOfThreeNumbers {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Declare count of numbers
        double count = 3.0;

        // Take three numbers as input
        System.out.print("Enter first number: ");
        double firstNumber = input.nextDouble();

        System.out.print("Enter second number: ");
        double secondNumber = input.nextDouble();

        System.out.print("Enter third number: ");
        double thirdNumber = input.nextDouble();

        // Compute average
        double average = (firstNumber + secondNumber + thirdNumber) / count;

        // Display the result
        System.out.println("The average of the three numbers is " + average);

        // Close Scanner stream
        input.close();
    }
}

