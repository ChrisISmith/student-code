package com.techelevator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SameFirstLastTest {

    @Test
    public void isItTheSame_returns_true_given_array_616() {
        // Arrange
        int[] input = new int[] { 6, 1, 6 };
        SameFirstLast sut = new SameFirstLast();

        // Act
        boolean output = sut.isItTheSame(input);

        // Assert
        assertEquals(true, output);
    }

    @Test
    public void isItTheSame_returns_true_given_array_9() {
        // Arrange
        int[] input = new int[] { 9 };
        SameFirstLast sut = new SameFirstLast();

        // Act
        boolean output = sut.isItTheSame(input);

        // Assert
        assertEquals(true, output);

    }

    @Test
    public void isItTheSame_returns_false_given_null() {
        // Arrange
        int[] input = new int[0];
        SameFirstLast sut = new SameFirstLast();

        // Act
        boolean output = sut.isItTheSame(input);

        // Assert
        assertEquals(false, output);
    }

    @Test
    public void isItTheSame_returns_true_given_array_empty() {
        // Arrange
        int[] input = null;
        SameFirstLast sut = new SameFirstLast();

        // Act
        boolean output = sut.isItTheSame(input);

        // Assert
        assertEquals(false, output);
    }
}
