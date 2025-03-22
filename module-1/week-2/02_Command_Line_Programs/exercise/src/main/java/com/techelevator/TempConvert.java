package com.techelevator;
import java.util.Scanner;  // initializes the scanner
public class TempConvert {

	public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Create a `Scanner` to read from `System.in`
        System.out.print("Please enter the temperature: ");  // prompt user to enter a length

        String tempToConvert = input.nextLine();   // stores user input
        int tempStart = Integer.parseInt(tempToConvert);  // converts user input to an int from a string


        System.out.print("Is the temperature in (C)elsius, or (F)ahrenheit?: ");  // prompts user for starting units
        String convertFrom = input.nextLine();  // holds units input from user

        double tempEnd;


        if(convertFrom.equalsIgnoreCase("f")){
            tempEnd = ((tempStart - 32) / 1.8 );
            int tempOutput = (int)tempEnd;
            System.out.println(tempStart + "F is " + tempOutput + "C.");
        }else if(convertFrom.equalsIgnoreCase("c")) {
            tempEnd = (tempStart * 1.8 + 32);
            int tempOutput = (int)tempEnd;
            System.out.println(tempStart + "C is " + tempOutput + "F.");
        }
	}

}
