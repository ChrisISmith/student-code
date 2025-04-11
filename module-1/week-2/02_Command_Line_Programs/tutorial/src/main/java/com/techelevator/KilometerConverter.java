package com.techelevator;

import java.util.Scanner;

public class KilometerConverter {

    public static void main(String[] args) {  //adds an empty main method
        Scanner input = new Scanner(system.in); //Create a `Scanner` to read from `System.in`

        System.out.print("Enter a kilometer value to start at: ");
        String value = input.nextLine();
        int kilometterStart = Integer.parseInt(value);

        System.out.print("Enter a kilometer value to end with: ");
        value = input.nextLine();
        int kilometerEnd = Integer.parseInt(value);

        System.out.print("How many should it increment by: ");
        value = input.nextLine();
        int incrementBy = Integer.parseInt(value);

        System.out.println("Going from " + kilometerStart + "km to " + kilometerEnd +
        "km in increments of " + incrementBy + "km.");  // express what you plan to do 

        for(int km = kilometerStart; km <= kilometerEnd; km += incrementBy){
            double miles = kilometersToMiles(km);
            System.out.println(km + "km is " + miles + "mi.");
        }
    }
    public static double kilometersToMiles(int kilometers) {
    final double MILES_PER_KILOMETER = 0.621371;
    return kilometers * MILES_PER_KILOMETER;
}
