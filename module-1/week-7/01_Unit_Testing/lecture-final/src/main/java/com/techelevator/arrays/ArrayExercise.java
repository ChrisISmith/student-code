package com.techelevator.arrays;

import java.util.Arrays;

public class ArrayExercise {

    /*
        arrayToReverse -> [ 1, 3, 5, 10 ]
                             j
        reversedArray   -> [ 10, 5, 3, 1 ]
                                       i
        i = 3
        j = 0
     */
    public int[] reverseArray(int[] arrayToReverse) {
        if (arrayToReverse == null) {
            return null;
        }

        int[] reversedArray = new int[arrayToReverse.length];

        for (int i = 0, j = arrayToReverse.length - 1; i < reversedArray.length && j >= 0; i++, j--) {
            reversedArray[i] = arrayToReverse[j];
        }

        return reversedArray;
    }
}
