package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

// Class to check whether a number is positive, negative, or zero
public class NumberSignChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number > 0) {
            System.out.println("positive");
        } else if (number < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }

        input.close();
    }
}
