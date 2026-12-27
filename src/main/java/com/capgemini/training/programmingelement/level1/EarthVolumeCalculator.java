package com.capgemini.training.programmingelement.level1;

// Class to compute the volume of Earth in cubic km and cubic miles
public class EarthVolumeCalculator {
    public static void main(String[] args) {
        double radiusKm = 6378.0;
        double kmToMilesFactor = 0.621371;
        double sphereFactor = 4.0 / 3.0;

        double volumeKm3 = sphereFactor * Math.PI * Math.pow(radiusKm, 3);
        double radiusMiles = radiusKm * kmToMilesFactor;
        double volumeMiles3 = sphereFactor * Math.PI * Math.pow(radiusMiles, 3);

        System.out.println("The volume of earth in cubic kilometers is " + volumeKm3 +
                " and cubic miles is " + volumeMiles3);
    }
}

