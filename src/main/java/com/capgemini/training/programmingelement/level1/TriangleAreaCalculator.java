package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

// Class to calculate area of a triangle in square inches and square centimeters
public class TriangleAreaCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double cmPerInch = 2.54;
        double sqCmPerSqInch = cmPerInch * cmPerInch;

        System.out.print("Enter base of the triangle (in inches): ");
        double base = input.nextDouble();

        System.out.print("Enter height of the triangle (in inches): ");
        double height = input.nextDouble();

        double areaSqInches = 0.5 * base * height;
        double areaSqCm = areaSqInches * sqCmPerSqInch;

        System.out.println("The Area of the triangle is " + areaSqInches +
                " square inches and " + areaSqCm + " square centimeters");
        input.close();
    }
}
