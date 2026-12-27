package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

// Class to check if the first number is the smallest of three numbers
public class FirstSmallestChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int number1 = input.nextInt();
        System.out.print("Enter second number: ");
        int number2 = input.nextInt();
        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        boolean isFirstSmallest = (number1 <= number2 && number1 <= number3);
        System.out.println("Is the first number the smallest? " + isFirstSmallest);

        input.close();
    }
}
