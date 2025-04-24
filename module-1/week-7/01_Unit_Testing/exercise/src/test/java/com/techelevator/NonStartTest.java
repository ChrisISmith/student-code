package com.techelevator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NonStartTest {

    @Test
    public void getPartialString_return_otuzz_given_hot_and_fuzz(){
        // Arrange
        NonStart sut = new NonStart();

        // Act
        String result = sut.getPartialString("hot", "fuzz");

        // Assert
        assertEquals("otuzz", result);
    }

    @Test
    public void getPartialString_return_range_given_empty_and_orange(){
        // Arrange
        NonStart sut = new NonStart();

        // Act
        String result = sut.getPartialString("", "orange");

        // Assert
        assertEquals("range", result);
    }

    @Test
    public void getPartialString_return_ruit_given_fruit_and_empty(){
        // Arrange
        NonStart sut = new NonStart();

        // Act
        String result = sut.getPartialString("fruit", "");

        // Assert
        assertEquals("ruit", result);
    }

    @Test
    public void getPartialString_return_empty_given_empty_and_empty(){
        // Arrange
        NonStart sut = new NonStart();

        // Act
        String result = sut.getPartialString("", "");

        // Assert
        assertEquals("", result);
    }

    @Test
    public void getPartialString_return_empty_given_Null_and_Null(){
        // Arrange
        NonStart sut = new NonStart();

        // Act
        String result = sut.getPartialString(null, null);

        // Assert
        assertEquals("", result);
    }

}
