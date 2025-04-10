package com.techelevator.draw;

public class Card {
    // fields
    private String rank;
    private String suit;
    private boolean faceUp = true;

    // constructors
    public Card(String rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public Card(String rank, String suit, boolean faceUp) {
        this.rank = rank;
        this.suit = suit;
        this.faceUp = faceUp;
    }

    // getters / setters
    public String getRank() {
        return rank;
    }
    public void setRank(String rank) {
        this.rank = rank;
    }
    public String getSuit() {
        return suit;
    }

    public boolean isFaceUp() {
        return faceUp;
    }

    // derived property
    public String getColor() {
        if (suit.equalsIgnoreCase("SPADES") || suit.equalsIgnoreCase("CLUBS")) {
            return "Black";
        } else {
            return "Red";
        }
    }

    // methods
    public void flip() {
        faceUp = !faceUp;
    }

    public String display() {
        if (faceUp) {
            return rank + " of " + suit;
        } else {
            return "##";
        }
    }
}
