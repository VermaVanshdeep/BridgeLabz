package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

// Class to check whether a person is eligible to vote
public class VotingEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int votingAge = 18;

        System.out.print("Enter age: ");
        int age = input.nextInt();

        if (age >= votingAge) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }

        input.close();
    }
}
