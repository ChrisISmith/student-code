package com.techelevator;
import java.util.Scanner;  // initializes the scanner
public class Fibonacci {

	public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Create a `Scanner` to read from `System.in`
        System.out.print("Please enter a number: ");  // prompt user to enter a number to start with

        int fibonacciTarget = input.nextInt();  // stores user input

        int firstInt = 0; // first number in the sequence
        int secondInt = 1; // second number in the sequence

        System.out.print("Fibonacci Sequence: " + firstInt + ", " + secondInt); // print the first two numbers in case the user input is 0 or negative

        while (secondInt <= fibonacciTarget) {  // start loop to add more numbers to the sequence
            int newInt = firstInt + secondInt;  // add the first two numbers together to get next number
            if (newInt > fibonacciTarget) break;  // end loop early if the result goes over the target
            System.out.print(", " + newInt);  // print the new number
            firstInt = secondInt;  //  make the second number the new first number
            secondInt = newInt;  // make the next number the new second number

        }
        System.out.println(); // print the end result
	}

}
