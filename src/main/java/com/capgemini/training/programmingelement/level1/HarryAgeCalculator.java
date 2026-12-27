package com.capgemini.training.programmingelement.level1;

// Class to calculate Harry's age based on birth year and current year
public class HarryAgeCalculator {
    public static void main(String[] args) {
        String name = "Harry";
        int birthYear = 2000;
        int currentYear = 2024;
        int age = currentYear - birthYear;

        System.out.println(name + "'s age in " + currentYear + " is " + age);
    }
}
