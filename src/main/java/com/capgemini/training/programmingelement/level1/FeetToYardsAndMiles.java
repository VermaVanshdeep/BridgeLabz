package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

// Class to convert distance in feet to yards and miles
public class FeetToYardsAndMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double feetPerYard = 3.0;
        double yardsPerMile = 1760.0;

        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;

        System.out.println("The distance in yards is " + distanceInYards +
                " and in miles is " + distanceInMiles + " for " + distanceInFeet + " feet");
        input.close();
    }
}
