package com.techelevator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StringBitsTest {

    @Test
    public void getBits_returns_Hmn_given_Human() {
        // Arrange
        StringBits sut = new StringBits();

        // Act
        String results = sut.getBits("Human");

        // Assert
        assertEquals("Hmn", results);
    }

    @Test
    public void getBits_returns_Srrz_given_Surprize() {
        // Arrange
        StringBits sut = new StringBits();

        // Act
        String results = sut.getBits("Surprize");

        // Assert
        assertEquals("Srrz", results);
    }

    @Test
    public void getBits_returns_null_given_null() {
        // Arrange
        StringBits sut = new StringBits();

        // Act
        String results = sut.getBits(null);

        // Assert
        assertEquals("", results);
    }

    @Test
    public void getBits_returns_empty_given_empty_string() {
        // Arrange
        StringBits sut = new StringBits();
        String input = "";

        // Act
        String results = sut.getBits(input);

        // Assert
        assertEquals("", results);
    }

}
