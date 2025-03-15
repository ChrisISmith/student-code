package com.techelevator;

public class Tutorial {

    public static void main(String[] args) {

        // write your code here
        int i;
        for (i = 0; i <= 5; i++) {
            System.out.println(i);
        }

        for (i = 10; i >= 0; i--) {
            System.out.println(i);
        }

        int[] forcastTemperatures = new int[5];

        forcastTemperatures[0] = 72;
        forcastTemperatures[1] = 78;
        forcastTemperatures[2] = 58;
        forcastTemperatures[3] = 79;
        forcastTemperatures[4] = 74;

        forcastTemperatures[2] += 10;

        for (i=0; i < forcastTemperatures.length; i++) {
            System.out.println(forcastTemperatures[i]);
        }

        int highestTempratureValue = forcastTemperatures[0];
        int highestTempratureIndex = 0;

        for (int j = 1; j < forcastTemperatures.length; j++) {
            if (forcastTemperatures[j] > highestTempratureValue) {
                highestTempratureValue = forcastTemperatures[j];
                highestTempratureIndex = j;
            }
        }
        System.out.println("The highest temprature is " + highestTempratureValue);
        System.out.println("The highest temprature is in " + (highestTempratureIndex + 1) + " days");




    }
}
