package com.techelevator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Lucky13Test {

    @Test
    public void getLucky_return_false_given_array_8675309(){
        // Arrange
        int[] input = { 8, 6, 7, 5, 3, 0, 9 };
        Lucky13 sut = new Lucky13();

        // Act
        boolean output = sut.getLucky(input);

        // Assert
        assertFalse(output);
    }

    @Test
    public void getLucky_return_false_given_array_1812(){
        // Arrange
        int[] input = { 1, 8, 1, 2 };
        Lucky13 sut = new Lucky13();

        // Act
        boolean output = sut.getLucky(input);

        // Assert
        assertFalse(output);
    }

    @Test
    public void getLucky_return_true_given_array_4242025(){
        // Arrange
        int[] input = { 4, 2, 4, 2, 0, 2, 5 };
        Lucky13 sut = new Lucky13();

        // Act
        boolean output = sut.getLucky(input);

        // Assert
        assertTrue(output);
    }

    @Test
    public void getLucky_return_true_given_null(){
        // Arrange
        int[] input = null;
        Lucky13 sut = new Lucky13();

        // Act
        boolean output = sut.getLucky(input);

        // Assert
        assertTrue(output);
    }

    @Test
    public void getLucky_return_true_given_empty_array(){
        // Arrange
        int[] input = new int[0];
        Lucky13 sut = new Lucky13();

        // Act
        boolean output = sut.getLucky(input);

        // Assert
        assertTrue(output);
    }

}
