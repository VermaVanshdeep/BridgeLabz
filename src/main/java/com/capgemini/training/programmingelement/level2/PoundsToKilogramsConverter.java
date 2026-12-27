package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Class to convert weight from pounds to kilograms
public class PoundsToKilogramsConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double conversionFactor = 2.2;

        System.out.print("Enter weight in pounds: ");
        double weightInPounds = input.nextDouble();

        double weightInKg = weightInPounds / conversionFactor;

        System.out.println("The weight of the person in pound is " + weightInPounds +
                " and in kg is " + weightInKg);
        input.close();
    }
}
