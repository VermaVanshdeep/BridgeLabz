package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

// Class to find the side length of a square from its perimeter
public class SquareSideCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numberOfSides = 4;

        System.out.print("Enter the perimeter of the square: ");
        double perimeter = input.nextDouble();

        double side = perimeter / numberOfSides;

        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
        input.close();
    }
}
