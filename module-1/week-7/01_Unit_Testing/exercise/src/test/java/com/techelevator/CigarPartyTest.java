package com.techelevator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CigarPartyTest {
    @Test
    public void hasMinimumCigars_should_return_true_when_40_cigars_during_weekend() {
        // Arrange because testing and int wil add in act
        CigarParty sut = new CigarParty();

        // Act use edge case of 40 cigars
        boolean result = sut.haveParty(40, true);

        // Assert
        assertTrue(result);
    }

    @Test
    public void hasMinimumCigars_should_return_true_when_50_cigars_during_the_week() {
        // Arrange because testing and int wil add in act
        CigarParty sut = new CigarParty();

        // Act use edge case of 40 cigars
        boolean result = sut.haveParty(50, false);

        // Assert
        assertTrue(result);
    }

    @Test
    public void hasMinimumCigars_should_return_true_when_70_cigars_during_weekend() {
        // Arrange because testing and int wil add in act
        CigarParty sut = new CigarParty();

        // Act use edge case of 40 cigars
        boolean result = sut.haveParty(70, true);

        // Assert
        assertTrue(result);
    }

    @Test
    public void hasMinimumCigars_should_return_false_when_20_cigars_during_week() {
        // Arrange because testing and int wil add in act
        CigarParty sut = new CigarParty();

        // Act use failing case of 20 cigars
        boolean result = sut.haveParty(20, true);

        // Assert
        assertFalse(result, "did not meet the minimum number of cigars");
    }

    @Test
    public void hasMinimumCigars_should_return_false_when_75_cigars_and_not_weekend() {
        // Arrange because testing and int wil add in act
        CigarParty sut = new CigarParty();

        // Act use failing case of 75 cigars during the week
        boolean result = sut.haveParty(75, false);

        // Assert
        assertFalse(result, "too many cigars during the week");
    }
}
