package com.example.blackjack;

public class Card {
    private String suit; // Suit (♠, ♥, ♦, ♣)
    private String rank; // Rank (2, 3, 4, ..., J, Q, K, A)

    public Card(String suit, String rank) {
        this.suit = suit;
        this.rank = rank;
    }

    public String getSuit() {
        return suit;
    }

    public String getRank() {
        return rank;
    }

    public int getValue() {
        switch (rank) {
            case "A":
                return 11; // Can be worth 1, but we start with 11
            case "K":
            case "Q":
            case "J":
                return 10;
            default:
                return Integer.parseInt(rank); // For numeric cards
        }
    }

    public String getImageFileName() {
        String suitInitial = "";
        switch (suit) {
            case "♠":
                suitInitial = "S";
                break;
            case "♥":
                suitInitial = "H";
                break;
            case "♦":
                suitInitial = "D";
                break;
            case "♣":
                suitInitial = "C";
                break;
        }
        return suitInitial + rank + ".png";
    }

    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}
