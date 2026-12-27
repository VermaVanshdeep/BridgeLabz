package com.capgemini.training.practiceproblems;

import java.util.Scanner;

// Class to convert distance in kilometers to miles
public class KilometersToMilesConverter {
    private static final double KM_TO_MILES_FACTOR = 0.621371;

    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take distance in kilometers as input
        System.out.print("Enter distance in kilometers: ");
        double kilometers = input.nextDouble();

        // Compute distance in miles
        double miles = kilometers * KM_TO_MILES_FACTOR;

        // Display the result
        System.out.println(kilometers + " km in miles is " + miles);

        // Close Scanner stream
        input.close();
    }
}
