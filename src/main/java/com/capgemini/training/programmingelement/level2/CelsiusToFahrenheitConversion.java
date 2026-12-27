package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

// Class to convert temperature from Celsius to Fahrenheit
public class CelsiusToFahrenheitConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        double fahrenheitResult = (celsius * 9.0 / 5.0) + 32.0;

        System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");
        input.close();
    }
}

