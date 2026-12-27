package com.capgemini.training.practiceproblems;

import java.util.Scanner;

// Class to calculate the volume of a cylinder
public class CylinderVolumeCalculator {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take radius and height as input
        System.out.print("Enter the radius of the cylinder: ");
        double radius = input.nextDouble();

        System.out.print("Enter the height of the cylinder: ");
        double height = input.nextDouble();

        // Compute volume of the cylinder
        double volume = Math.PI * Math.pow(radius, 2) * height;

        // Display the result
        System.out.println("The volume of the cylinder is " + volume);

        // Close Scanner stream
        input.close();
    }
}

