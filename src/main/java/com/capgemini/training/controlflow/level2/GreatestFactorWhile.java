package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

// Class to find the greatest factor of a number besides itself using a while loop
public class GreatestFactorWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();
        int greatestFactor = 1;
        int counter = number - 1;

        while (counter >= 1) {
            if (number % counter == 0) {
                greatestFactor = counter;
                break;
            }
            counter--;
        }

        System.out.println("Greatest factor of " + number + " besides itself is " + greatestFactor);
        input.close();
    }
}
