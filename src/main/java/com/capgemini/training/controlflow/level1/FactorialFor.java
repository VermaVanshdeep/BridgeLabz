package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

// Class to compute factorial of a positive integer using a for loop
public class FactorialFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number >= 1) {
            long factorial = 1;

            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a natural number.");
        }

        input.close();
    }
}
