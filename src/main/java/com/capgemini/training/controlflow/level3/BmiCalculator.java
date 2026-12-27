package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

// Class to calculate BMI and determine weight status
public class BmiCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight (in kg): ");
        double weightKg = input.nextDouble();
        System.out.print("Enter height (in cm): ");
        double heightCm = input.nextDouble();

        double heightMeters = heightCm / 100.0;
        double bmi = weightKg / (heightMeters * heightMeters);
        String status;

        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi <= 24.9) {
            status = "Normal";
        } else if (bmi <= 39.9) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        System.out.printf("BMI: %.2f kg/m^2%n", bmi);
        System.out.println("Status: " + status);
        input.close();
    }
}
