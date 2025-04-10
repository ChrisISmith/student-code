package com.techelevator.draw;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    // Fields
    private List<Card> cards = new ArrayList<>();

    // Constructors
    public Deck() {
        String[] ranks = { "Ace", "Two", "Three", "Four", "Five", "Six" };
        String[] suits = { "Spades", "Hearts", "Clubs", "Diamonds" };

        for (String rank : ranks) {
            for (String suit : suits) {
                Card myCard = new Card(rank, suit);
                cards.add(myCard);
            }
        }
    }

    public Deck(List<Card> cards) {
        this.cards = new ArrayList<>(cards);
    }

    // methods
    public Card dealOne() {
        return cards.remove(cards.size() - 1);
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }
}
