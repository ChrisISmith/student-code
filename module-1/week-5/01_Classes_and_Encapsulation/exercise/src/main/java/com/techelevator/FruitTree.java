package com.techelevator;

public class FruitTree {
    // Add the instance variables
    private String typeOfFruit;
    private int piecesOfFruitLeft;

    public String getTypeOfFruit() {
    return typeOfFruit;
    }

    public int getPiecesOfFruitLeft() {
    return piecesOfFruitLeft;
    }

    public FruitTree(String typeOfFruit, int startingPiecesOfFruit) {
    this.typeOfFruit = typeOfFruit;
    this.piecesOfFruitLeft = startingPiecesOfFruit;
    }

    public FruitTree(){}

    public boolean pickFruit(int numberOfPiecesToRemove) {
        if (piecesOfFruitLeft >= numberOfPiecesToRemove) { // If there are enough pieces left on the tree, it "picks" the fruit
            piecesOfFruitLeft -= numberOfPiecesToRemove;
            return true; // The method returns `true` if there were enough pieces left to pick.
        }
        return false;  // It returns `false` if no fruit was picked
    }

}
