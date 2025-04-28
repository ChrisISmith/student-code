package com.techelevator.strings;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StringExerciseTest {

    @Test
    public void hasBad_returns_true() {
        // Arrange
        StringExercise sut = new StringExercise();

        // Assert
        assertTrue(sut.hasBad("badxx"));
        assertTrue(sut.hasBad("xbadxx"));
    }


    @Test
    public void hasBad_returns_false() {
        // Arrange
        StringExercise sut = new StringExercise();

        // Assert
        assertFalse(sut.hasBad("xxbadxx"));
        assertFalse(sut.hasBad(""));
        assertFalse(sut.hasBad(null));
    }


    @Test
    public void hasBad_returns_true_given_badxx() {
        // Arrange
        StringExercise sut = new StringExercise();

        // Act
        boolean result = sut.hasBad("badxx");

        // Assert
        assertTrue(result);
    }

    @Test
    public void hasBad_returns_true_given_xbadxx() {
        // Arrange
        StringExercise sut = new StringExercise();

        // Act
        boolean result = sut.hasBad("xbadxx");

        // Assert
        assertTrue(result);
    }

    @Test
    public void hasBad_returns_false_given_xxbadxx() {
        // Arrange
        StringExercise sut = new StringExercise();

        // Act
        boolean result = sut.hasBad("xxbadxx");

        // Assert
        assertFalse(result);
    }

    @Test
    public void hasBad_returns_false_given_Badxx() {
        // Arrange
        StringExercise sut = new StringExercise();

        // Act
        boolean result = sut.hasBad("Badxx");

        // Assert
        assertFalse(result);
    }

    @Test
    public void hasBad_returns_false_given_empty_string() {
        // Arrange
        StringExercise sut = new StringExercise();

        // Act
        boolean result = sut.hasBad("");

        // Assert
        assertFalse(result);
    }

    @Test
    public void hasBad_returns_false_given_null() {
        // Arrange
        StringExercise sut = new StringExercise();

        // Act
        boolean result = sut.hasBad(null);

        // Assert
        assertFalse(result);
    }
}
