package com.techelevator.fruittree;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FruitTreeTest {

    /**
     *
     * @BeforeAll
     * @BeforeEach
     * @AfterEach
     * @AfterAll
     * @Test
     *
     */

    private FruitTree fruitTree;

    @BeforeEach
    public void setup() {
        fruitTree = new FruitTree("Apple", 10);
    }


    @Test
    public void constructor_initializes_fruit_tree_correctly() {
        // Assert
        assertEquals("Apple", fruitTree.getTypeOfFruit());
        assertEquals(10, fruitTree.getPiecesOfFruitLeft());
    }

    @Test
    public void pickFruit_returns_true_given_fewer_pieces_than_tree_has() {
        // Arrange

        // Act
        boolean didPickFruit = fruitTree.pickFruit(9);

        // Assert
        assertTrue(didPickFruit);
        assertEquals(1, fruitTree.getPiecesOfFruitLeft());
    }

    @Test
    public void pickFruit_returns_true_given_exact_pieces_that_tree_has() {
        // Arrange

        // Act
        boolean didPickFruit = fruitTree.pickFruit(10);

        // Assert
        assertTrue(didPickFruit);
        assertEquals(0, fruitTree.getPiecesOfFruitLeft());
    }

    @Test
    public void pickFruit_returns_false_given_more_pieces_than_tree_has() {
        // Arrange

        // Act
        boolean didPickFruit = fruitTree.pickFruit(11);

        // Assert
        assertFalse(didPickFruit);
        assertEquals(10, fruitTree.getPiecesOfFruitLeft());
    }

    @Test
    public void pickFruit_returns_false_given_negative_pieces_of_fruit() {
        // Arrange

        // Act
        boolean didPickFruit = fruitTree.pickFruit(-5);

        // Assert
        assertFalse(didPickFruit, "Should not be able to pick fruit given a negative value, but it did.");
        assertEquals(10, fruitTree.getPiecesOfFruitLeft());
    }

}
