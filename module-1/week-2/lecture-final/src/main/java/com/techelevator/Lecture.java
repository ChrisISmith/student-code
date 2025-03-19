package com.techelevator;

import java.util.Scanner;

public class Lecture {
    public static void main(String[] args) {
        // Arrays
                                // Index:   0  1  2  3  4
        int[] numbers = new int[5];     // [0, 0, 0, 0, 0]
        String[] names = new String[3]; // [null, null, null]

        // assign data into an array
        numbers[0] = 5; // [5, 0, 0, 0, 0]
        numbers[1] = 15; // [5, 15, 0, 0, 0]

        // short form way to initialize
        int[] numbersAgain = { 1, 2, 3, 4 }; // [1, 2, 3, 4]


        /*
            Default Values

            boolean -> false

            byte, short, int, long -> 0

            float, double -> 0.0

            char -> \u0000

            All reference types (all objects) -> null
         */

        // Loops


        // Strings
        String s = "Walt";
        String t = "T";
        String t2 = "T";

        String s2 = new String("S");


        String lowercaseS = s.toLowerCase();
        String uppercaseS = s.toUpperCase();

        int howLong = s.length();

        boolean sContainsW = s.contains("w");
        int indexOfA = s.indexOf("al");  // indexOf returns the first index where the character or substring is found. if there isn't a match, it returns -1
        int lastIndexOfA = s.lastIndexOf("al"); // lastIndexOf returns the last index ...

        String sReplaced = s.replace("Wa", "X"); // Xlt

        char chatAt0 = s.charAt(0); // -> 'W'
        char chatAt1 = s.charAt(1); // -> 'a'

        for (int i = 0; i < s.length(); i++) {
            char currChar = s.charAt(i);
            System.out.println(currChar);
        }

        String lt = s.substring(2); // "lt"
        String l = s.substring(2, 3); // "l"

        String stringToSplit = "Walt Impellicceiri";
        String csv = "1,2,3,4,5,6";

        String[] nameParts = stringToSplit.split(" "); // ["Walt", "Impellicceiri"]
        String[] csvParts = csv.split(","); // ["1", "2", "3", "4", "5", "6"]


        // Assignment Operator
        // Equality operator / checking
        String one = "One";
        String oneAgain = "One";
        if (one.equals(oneAgain)) {
            System.out.println("One and OneAgain are the same");
        } else {
            System.out.println("One and OneAgain are NOT the same");
        }

        boolean[] abc = { true, true, false, true}; // [true, true, false, true]
        boolean[] xyz = abc; // [true, true, true, true]
        xyz[2] = true;
        System.out.println(abc[2]);


        // Command-Line Programs
        Scanner scanner = new Scanner(System.in);

        String userInput = scanner.nextLine();

        int parsedInt = Integer.parseInt(userInput);
        double parsedDouble = Double.parseDouble(userInput);

        System.out.println();

    }


    /*
        Example problems
     */

    /*            0  1  2  3
        array -> [1, 2, 5, 10]
        theSum -> 18
        i -> 4
     */
    public int sum(int[] array) {
        int theSum = 0;

        for (int i = 0; i < array.length; i++) {
            theSum = theSum + array[i];
        }

        return theSum;
    }


    /*
        array -> [1, 2, 5, 10]
     */
    public int sumUsingEnhancedFor(int[] array) {
        int theSum = 0;

        for (int currNumber : array) {
            theSum = theSum + currNumber;
        }

        return theSum;
    }

    public int sumUsingWhile(int[] array) {
        int theSum = 0;

        int i = 0;
        while (i < array.length) {
            theSum = theSum + array[i];

            i++;
        }

        return theSum;
    }

    public int sumUsingDoWhile(int[] array) {
        int theSum = 0;

        int i = 0;
        if (array.length > 0) {
            do {
                theSum = theSum + array[i];

                i++;
            } while (i < array.length);
        }

        return theSum;
    }



    /*
        [ 1, 5, 10, -6, 3 ]
                           ^
          largest -> 10
     */
    public int maxValue(int[] numbers) {
        int largest = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        return largest;
    }

    /*
        array -> [ 1, 5, 10, -6, 3 ]
                                    ^
        value ->  7
     */
    public boolean containsValue(int[] numbers, int value) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == value) {
                return true;
            }
        }

        return false;
    }

    public int containsValueHowManyTimes(int[] numbers, int value) {
        int count = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == value) {
                count++;
            }
        }

        return count;
    }


    /*
        array -> [ 1, 5, 10, -6, 3, 5 ]
                   ^
                      ^

        "The Word is Top"
     */
    public boolean hasDuplicate(String s) {

        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j < s.length(); j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    return true;
                }
            }
        }

        return false;
    }
}
