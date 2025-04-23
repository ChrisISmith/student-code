package com.techelevator.maps;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MapsExerciseTest {

    @Test
    public void wordCount_returns_ba2_black1_sheep1_given_ba_ba_black_sheep() {
        // Arrange
        MapsExercise sut = new MapsExercise();
        String[] words = { "ba", "ba", "black", "sheep" };

        // Act
        Map<String, Integer> output = sut.wordCount(words);

        // Assert
        assertEquals(4, output.size());
        assertEquals(2, output.get("ba"));
        assertEquals(1, output.get("black"));
        assertEquals(1, output.get("sheep"));
    }

    @Test
    public void wordCount_returns_Ba1_ba1_black1_sheep1_given_Ba_ba_black_sheep() {
        // Arrange
        MapsExercise sut = new MapsExercise();
        String[] words = { "Ba", "ba", "black", "sheep" };

        Map<String, Integer> expected = new HashMap<>();
        expected.put("Ba", 1);
        expected.put("ba", 1);
        expected.put("black", 1);
        expected.put("sheep", 1);

        // Act
        Map<String, Integer> output = sut.wordCount(words);

        // Assert
        assertEquals(expected, output);
    }

    @Test
    public void wordCount_returns_empty_map_given_null() {
        // Arrange
        MapsExercise sut = new MapsExercise();

        // Act
        Map<String, Integer> output = sut.wordCount(null);

        // Assert
        assertEquals(0, output.size());
    }

    @Test
    public void wordCount_returns_empty_map_given_empty_array() {
        // Arrange
        MapsExercise sut = new MapsExercise();
        String[] words = new String[0];

        // Act
        Map<String, Integer> output = sut.wordCount(words);

        // Assert
        assertEquals(0, output.size());
    }

}
