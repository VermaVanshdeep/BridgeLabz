package com.capgemini.training.programmingelement.level1;

// Class to calculate Sam's average percentage mark in PCM
public class SamPcmAverage {
    public static void main(String[] args) {
        String name = "Sam";
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        int numberOfSubjects = 3;
        double averagePercent = (mathsMarks + physicsMarks + chemistryMarks) / (double) numberOfSubjects;

        System.out.println(name + "'s average mark in PCM is " + averagePercent);
    }
}

