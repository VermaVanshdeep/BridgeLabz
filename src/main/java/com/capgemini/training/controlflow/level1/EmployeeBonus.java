package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

// Class to calculate employee bonus based on years of service
public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double bonusRate = 0.05;
        int requiredYears = 5;

        System.out.print("Enter salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        double bonus = 0.0;
        if (yearsOfService > requiredYears) {
            bonus = salary * bonusRate;
        }

        System.out.println("Bonus amount: " + bonus);
        input.close();
    }
}
