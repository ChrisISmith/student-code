package com.techelevator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class MaxEnd3Test {

    @Test
    public void makeArray_returns_4_4_4_given_1_7_4() {
        // Arrange
        int[] input = new int[] { 1, 7, 4 };
        int[] expected = new int[] { 4, 4, 4 };
        MaxEnd3 sut = new MaxEnd3();

        // Act
        int[] output = sut.makeArray(input);

        // Assert
        assertArrayEquals(expected, output);
    }

    @Test
    public void makeArray_returns_7_7_7_given_7_1_4() {
        // Arrange
        int[] input = new int[] { 7, 1, 4 };
        int[] expected = new int[] { 7, 7, 7 };
        MaxEnd3 sut = new MaxEnd3();

        // Act
        int[] output = sut.makeArray(input);

        // Assert
        assertArrayEquals(expected, output);
    }

    /*
    @Test
    public void makeArray_returns_empty_given_empty() {
        // Arrange
        int[] input = null;
        int[] expected = null;
        MaxEnd3 sut = new MaxEnd3();

        // Act
        int[] output = sut.makeArray(input);

        // Assert
        assertNull(output);
    }
*/
}
