package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

// Class to count down from user input to 1 using a for loop
public class RocketCountdownFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter countdown starting number: ");
        int startValue = input.nextInt();

        for (int counter = startValue; counter >= 1; counter--) {
            System.out.println(counter);
        }

        input.close();
    }
}
