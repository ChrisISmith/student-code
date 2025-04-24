package com.techelevator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class FrontTimesTest {

    @Test
    public void generateString_return_helhelhelhel_given_hello_and_4() {
        // Arrange
        FrontTimes sut = new FrontTimes();

        // Act
        String result = sut.generateString("hello", 4);

        // Assert
        assertEquals("helhelhelhel", result);
    }


    @Test
    public void generateString_return_poppop_given_pop_and_2() {
        // Arrange
        FrontTimes sut = new FrontTimes();

        // Act
        String result = sut.generateString("pop", 2);

        // Assert
        assertEquals("poppop", result);
    }

    @Test
    public void generateString_return_bababababa_given_ba_and_5() {
        // Arrange
        FrontTimes sut = new FrontTimes();

        // Act
        String result = sut.generateString("ba", 5);

        // Assert
        assertEquals("bababababa", result);
    }

    @Test
    public void generateString_return_null_given_null_and_1() {
        // Arrange
        FrontTimes sut = new FrontTimes();

        // Act
        String result = sut.generateString(null, 1);

        // Assert
        assertNull(null, result);
    }
}
