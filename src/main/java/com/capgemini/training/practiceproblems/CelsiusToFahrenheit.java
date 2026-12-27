package com.capgemini.training.practiceproblems;

import java.util.Scanner;

// Class to convert temperature from Celsius to Fahrenheit
public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take temperature in Celsius from user
        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        // Compute temperature in Fahrenheit
        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;

        // Display the result
        System.out.println(celsius + " Celsius in Fahrenheit is " + fahrenheit);

        // Close Scanner stream
        input.close();
    }
}
