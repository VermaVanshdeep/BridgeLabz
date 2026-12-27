package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

// Class to check Leap Year using multiple if-else statements
public class LeapYearMultipleIf {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter year (>= 1582): ");
        int year = input.nextInt();

        if (year < 1582) {
            System.out.println("LeapYear program only works for year >= 1582.");
        } else if (year % 400 == 0) {
            System.out.println(year + " is a Leap Year");
        } else if (year % 100 == 0) {
            System.out.println(year + " is not a Leap Year");
        } else if (year % 4 == 0) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        input.close();
    }
}
