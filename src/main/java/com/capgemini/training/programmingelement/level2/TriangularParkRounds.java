package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Class to compute the number of rounds an athlete must run to complete 5 km
public class TriangularParkRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double targetDistanceMeters = 5000.0;

        System.out.print("Enter side 1 (meters): ");
        double side1 = input.nextDouble();

        System.out.print("Enter side 2 (meters): ");
        double side2 = input.nextDouble();

        System.out.print("Enter side 3 (meters): ");
        double side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;
        double rounds = targetDistanceMeters / perimeter;

        System.out.println("The total number of rounds the athlete will run is " +
                rounds + " to complete 5 km");
        input.close();
    }
}
