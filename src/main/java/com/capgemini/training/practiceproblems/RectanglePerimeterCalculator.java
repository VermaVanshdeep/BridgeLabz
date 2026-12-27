package com.capgemini.training.practiceproblems;

import java.util.Scanner;

// Class to calculate the perimeter of a rectangle
public class RectanglePerimeterCalculator {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take length and width as input
        System.out.print("Enter the length of the rectangle: ");
        double length = input.nextDouble();

        System.out.print("Enter the width of the rectangle: ");
        double width = input.nextDouble();

        // Compute perimeter
        double perimeter = 2.0 * (length + width);

        // Display the result
        System.out.println("The perimeter of the rectangle is " + perimeter);

        // Close Scanner stream
        input.close();
    }
}
