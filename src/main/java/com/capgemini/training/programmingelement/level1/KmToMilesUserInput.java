package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

// Class to convert user-entered kilometers to miles
public class KmToMilesUserInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double kmPerMile = 1.6;

        System.out.print("Enter distance in km: ");
        double km = input.nextDouble();
        double totalMiles = km / kmPerMile;

        System.out.println("The total miles is " + totalMiles + " mile for the given " + km + " km");
        input.close();
    }
}
