package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

// Class to find the greatest factor of a number besides itself using a for loop
public class GreatestFactorFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();
        int greatestFactor = 1;

        for (int i = number - 1; i >= 1; i--) {
            if (number % i == 0) {
                greatestFactor = i;
                break;
            }
        }

        System.out.println("Greatest factor of " + number + " besides itself is " + greatestFactor);
        input.close();
    }
}
