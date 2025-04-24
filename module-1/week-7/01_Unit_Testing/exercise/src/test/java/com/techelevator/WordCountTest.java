package com.techelevator;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WordCountTest {

    @Test
    public void wordCount_returns_twinkle2_little1_start1_given_twinkle_twinkle_little_star() {

        // Arrange
        WordCount sut = new WordCount();
        String[] words = { "twinkle", "twinkle", "little", "star" };

        // Act
        Map<String, Integer> output = sut.getCount(words);

        // Assert
        assertEquals(3, output.size());
        assertEquals(2, output.get("twinkle"));
        assertEquals(1, output.get("little"));
        assertEquals(1, output.get("star"));
    }

    @Test
    public void wordCount_returns_Twinkle1_twinkle1_little1_start1_given_Twinkle_twinkle_little_star() {

        // Arrange
        WordCount sut = new WordCount();
        String[] words = { "Twinkle", "twinkle", "little", "star" };

        Map<String, Integer> expected = new HashMap<>();
        expected.put("Twinkle", 1);
        expected.put("twinkle", 1);
        expected.put("little", 1);
        expected.put("star", 1);

        // Act
        Map<String, Integer> output = sut.getCount(words);

        // Assert
        assertEquals(expected, output);
    }

    @Test
    public void wordCount_returns_empty_map_given_null() {
        // Arrange
        WordCount sut = new WordCount();

        // Act
        Map<String, Integer> output = sut.getCount(null);

        // Assert
        assertEquals(0, output.size());
    }

    @Test
    public void wordCount_returns_empty_map_given_empty_array() {
        // Arrange
        WordCount sut = new WordCount();
        String[] words = new String[0];

        // Act
        Map<String, Integer> output = sut.getCount(words);

        // Assert
        assertEquals(0, output.size());
    }
}
