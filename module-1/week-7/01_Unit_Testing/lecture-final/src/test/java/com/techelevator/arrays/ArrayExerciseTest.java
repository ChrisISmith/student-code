package com.techelevator.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayExerciseTest {

    @Test
    public void reverseArray_returns_5_2_1_given_1_2_5() {
        // Arrange
        int[] input = new int[] { 1, 2, 5 };
        int[] expected = new int[] { 5, 2, 1 };
        ArrayExercise sut = new ArrayExercise();

        // Act
        int[] output = sut.reverseArray(input);

        // Assert
        assertArrayEquals(expected, output);
    }

    @Test
    public void reverseArray_returns_5_given_5() {
        // Arrange
        int[] input = new int[] { 5 };
        int[] expected = new int[] { 5 };
        ArrayExercise sut = new ArrayExercise();

        // Act
        int[] output = sut.reverseArray(input);

        // Assert
        assertArrayEquals(expected, output);
    }

    @Test
    public void reverseArray_returns_empty_given_empty() {
        // Arrange
        int[] input = new int[0];
        int[] expected = new int[0];
        ArrayExercise sut = new ArrayExercise();

        // Act
        int[] output = sut.reverseArray(input);

        // Assert
        assertArrayEquals(expected, output);
    }

    @Test
    public void reverseArray_returns_null_given_null() {
        // Arrange
        ArrayExercise sut = new ArrayExercise();

        // Act
        int[] output = sut.reverseArray(null);

        // Assert
        assertNull(output);
    }
}
