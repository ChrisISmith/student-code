package com.techelevator;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class FinderTest {

    @Test
    public void findLargest_return_309_given_list_8675309() {
        // Arrange
        List<Integer> input = new ArrayList<>();
        Finder sut = new Finder();
        input.add(8);
        input.add(6);
        input.add(75);
        input.add(309);

        // Act
        int output = sut.findLargest(input);

        // Assert
        assertEquals( 309, output );
    }

    @Test
    public void findLargest_return_null_given_null() {
        // Arrange
        List<Integer> input = new ArrayList<>();
        Finder sut = new Finder();

        // Act
        Integer output = sut.findLargest(input);

        // Assert
        assertNull(output);
    }

    @Test
    public void findLargest_return_null_given_empty_list() {
        // Arrange
        List<Integer> input = new ArrayList<>();
        Finder sut = new Finder();

        // Act
        Integer output = sut.findLargest(input);

        // Assert
        assertNull(output);
    }
}
