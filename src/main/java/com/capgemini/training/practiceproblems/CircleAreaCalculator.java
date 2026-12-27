package com.capgemini.training.practiceproblems;

import java.util.Scanner;

// Class to calculate the area of a circle
public class CircleAreaCalculator {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take radius as input
        System.out.print("Enter the radius of the circle: ");
        double radius = input.nextDouble();

        // Compute area of the circle
        double area = Math.PI * Math.pow(radius, 2);

        // Display the result
        System.out.println("The area of the circle with radius " + radius + " is " + area);

        // Close Scanner stream
        input.close();
    }
}
