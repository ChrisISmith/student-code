package com.techelevator;
import java.util.Scanner;  // initializes the scanner
public class LinearConvert {

	public static void main(String[] args) {

        Scanner input = new Scanner(System.in); // Create a `Scanner` to read from `System.in`
        System.out.print("Please enter the length: ");  // prompt user to enter a length

        String lengthToConvert = input.nextLine();   // stores user input
        int lengthStart = Integer.parseInt(lengthToConvert);  // converts user input to an int from a string


        System.out.print("Is the measurement in (m)eters, or (f)eet?: ");  // prompts user for starting units
        String convertFrom = input.nextLine();  // holds units input from user

        final double METERS_PER_FOOT = 0.3048;   // create conversion constant
        final double FEET_PER_METER = 3.2808399;  // create conversion constant

        if(convertFrom.equals("f")){  // convert feet to meters
            int lengthEnd = (int)(lengthStart * METERS_PER_FOOT);  // convert double output to integer
            System.out.println(lengthStart + "f is " + lengthEnd + "m."); // print out the conversion
        } else if(convertFrom.equals("m")){  // convert meters to feet
            int lengthEnd = (int)(lengthStart * FEET_PER_METER);  // convert double output to integer
            System.out.println(lengthStart + "m is " + lengthEnd + "f."); // print out the conversion
        }
    }
}
