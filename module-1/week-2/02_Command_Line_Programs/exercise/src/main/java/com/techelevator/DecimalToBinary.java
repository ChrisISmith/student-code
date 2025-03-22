package com.techelevator;
import java.util.Scanner;  // initializes the scanner
public class DecimalToBinary {

	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Please enter in a series of decimal values (separated by spaces): ");
        String inputNumbers = input.nextLine();
        String oneOrZero;

        String[] eachNumber = inputNumbers.split(" ");
        for(int i = 0; i < eachNumber.length; i++) {
            String binaryOut = "";
            int binaryConversionStart = Integer.parseInt(eachNumber[i]);
            for (int bc = binaryConversionStart; bc > 0; bc /= 2) {
                oneOrZero = (bc % 2 == 0 ? "0" : "1");
                binaryOut = oneOrZero + binaryOut;
            }
            System.out.println(eachNumber[i] + " in /binary is " + binaryOut);
        }
	}

}
