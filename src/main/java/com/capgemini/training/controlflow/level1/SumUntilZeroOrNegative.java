package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

// Class to sum numbers until the user enters 0 or a negative number using break
public class SumUntilZeroOrNegative {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double total = 0.0;

        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double value = input.nextDouble();

            if (value <= 0.0) {
                break;
            }
            total += value;
        }

        System.out.println("Total sum is: " + total);
        input.close();
    }
}

