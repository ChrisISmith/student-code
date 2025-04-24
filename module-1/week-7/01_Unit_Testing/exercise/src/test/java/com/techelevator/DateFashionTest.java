package com.techelevator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DateFashionTest {

    @Test
    public void getATable_return_2_given_8_and_5() {
        // Arrange
        DateFashion sut = new DateFashion();

        // Act
        int output = sut.getATable(8,5);

        // Assert
        assertEquals(2, output);
    }

    @Test
    public void getATable_return_0_given_9_and_1() {
        // Arrange
        DateFashion sut = new DateFashion();

        // Act
        int output = sut.getATable(9,1);

        // Assert
        assertEquals(0, output);
    }

    @Test
    public void getATable_return_1_given_4_and_5() {
        // Arrange
        DateFashion sut = new DateFashion();

        // Act
        int output = sut.getATable(4,5);

        // Assert
        assertEquals(1, output);
    }

}
