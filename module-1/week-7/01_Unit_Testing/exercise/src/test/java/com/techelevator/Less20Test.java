package com.techelevator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Less20Test {

    @Test
    public void isLessThanMultipleOf20_return_true_given_38(){
        // Arrange
        Less20 sut = new Less20();

        // Act
        boolean result = sut.isLessThanMultipleOf20(38);

        // Assert
        assertTrue(result);
    }

    @Test
    public void isLessThanMultipleOf20_return_true_given_59(){
        // Arrange
        Less20 sut = new Less20();

        // Act
        boolean result = sut.isLessThanMultipleOf20(59);

        // Assert
        assertTrue(result);
    }

    @Test
    public void isLessThanMultipleOf20_return_false_given_45(){
        // Arrange
        Less20 sut = new Less20();

        // Act
        boolean result = sut.isLessThanMultipleOf20(45);

        // Assert
        assertFalse(result);
    }

}
