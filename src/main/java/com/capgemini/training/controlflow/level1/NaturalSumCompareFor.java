package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

// Class to compare natural number sum using for loop and formula
public class NaturalSumCompareFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number >= 1) {
            int formulaSum = number * (number + 1) / 2;
            int loopSum = 0;

            for (int i = 1; i <= number; i++) {
                loopSum += i;
            }

            System.out.println("Formula Sum: " + formulaSum);
            System.out.println("For Loop Sum: " + loopSum);
            System.out.println("Are both results equal? " + (formulaSum == loopSum));
        } else {
            System.out.println("The number " + number + " is not a natural number.");
        }

        input.close();
    }
}
