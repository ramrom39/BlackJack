package com.example.blackjack;

import java.util.ArrayList;

public class Player {
    private ArrayList<Card> hand;
    private int balance; // Player's balance

    public Player(int balance) {
        hand = new ArrayList<>();
        this.balance = balance;
    }

    public void addCard(Card card) {
        hand.add(card);
    }

    public int calculateHandValue() {
        int total = 0;
        int aces = 0;

        for (Card card : hand) {
            total += card.getValue();
            if (card.getRank().equals("A")) {
                aces++;
            }
        }

        // If there are aces and the total exceeds 21, the aces count as 1 instead of 11
        while (total > 21 && aces > 0) {
            total -= 10;
            aces--;
        }

        return total;
    }

    public ArrayList<Card> getHand() {
        return hand;
    }

    public int getBalance() {
        return balance;
    }

    public void adjustBalance(int amount) {
        balance += amount;
    }
}
