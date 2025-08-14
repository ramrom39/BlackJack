package com.example.blackjack;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class BlackJackController {
    private Deck deck;
    private Player player;
    private Player dealer;

    @FXML
    private HBox playerCardsBox, dealerCardsBox; // We will use HBox to display images in a row
    @FXML
    private Label playerPointsLabel, dealerPointsLabel, resultLabel;
    @FXML
    private Button hitButton, standButton;

    public void initialize() {
        resetGame(); // Call the method to start the game
    }

    public void resetGame() {
        deck = new Deck();
        player = new Player(100); // Initialize player with a balance, but we won't display it
        dealer = new Player(0);

        playerCardsBox.getChildren().clear();
        dealerCardsBox.getChildren().clear();

        hitButton.setDisable(false);
        standButton.setDisable(false);
        resultLabel.setText(""); // Clear the result message

        startNewRound();
    }

    public void startNewRound() {
        playerCardsBox.getChildren().clear(); // Clear previous cards
        dealerCardsBox.getChildren().clear(); // Clear previous cards

        // Deal two cards to the player and the dealer
        player.addCard(deck.drawCard());
        player.addCard(deck.drawCard());

        dealer.addCard(deck.drawCard());
        dealer.addCard(deck.drawCard());

        updateGameState();
    }

    public void updateGameState() {
        int playerValue = player.calculateHandValue();
        playerPointsLabel.setText("POINTS: " + playerValue);

        // Show the player's cards
        playerCardsBox.getChildren().clear();
        for (Card card : player.getHand()) {
            ImageView cardImageView = createCardImageView(card);
            playerCardsBox.getChildren().add(cardImageView);
        }

        // Show only the dealer's first card and its value
        if (!dealer.getHand().isEmpty()) {
            dealerCardsBox.getChildren().clear();
            dealerCardsBox.getChildren().add(createCardImageView(dealer.getHand().get(0))); // Show only the first card

            // Show the value of the dealer's first card
            int dealerFirstCardValue = dealer.getHand().get(0).getValue(); // Adjust according to your method for getting the value
            dealerPointsLabel.setText("POINTS: " + dealerFirstCardValue);
        }
    }

    private ImageView createCardImageView(Card card) {
        String imagePath = "file:/C:/Users/1DAM/Downloads/black-jack/images/" + card.getImageFileName();
        Image cardImage = new Image(imagePath);
        ImageView imageView = new ImageView(cardImage);
        imageView.setFitWidth(100); // Adjust the size of the cards
        imageView.setFitHeight(150);
        return imageView;
    }

    @FXML
    public void onHit() {
        // Save the last card that was added
        Card newCard = deck.drawCard();
        player.addCard(newCard);

        // Check the value of the hand after adding the new card
        int playerValue = player.calculateHandValue();

        if (playerValue > 21) {
            // The player has lost (went over 21)
            playerPointsLabel.setText("POINTS: " + playerValue);
            resultLabel.setText("You lost!");
            hitButton.setDisable(true);
            standButton.setDisable(true);

            // Show the last card that caused the loss
            ImageView lostCardImageView = createCardImageView(newCard);
            playerCardsBox.getChildren().add(lostCardImageView);
        } else {
            // Update points and game state
            playerPointsLabel.setText("POINTS: " + playerValue);
            updateGameState();
        }
    }

    @FXML
    public void onStand() {
        // The dealer plays
        while (dealer.calculateHandValue() < 17) {
            dealer.addCard(deck.drawCard());
        }

        // Compare hands
        int playerValue = player.calculateHandValue();
        int dealerValue = dealer.calculateHandValue();

        playerPointsLabel.setText("POINTS: " + playerValue);
        dealerPointsLabel.setText("POINTS: " + dealerValue);

        if (dealerValue > 21 || playerValue > dealerValue) {
            resultLabel.setText("YOU WIN!");
        } else if (playerValue == dealerValue) {
            resultLabel.setText("DRAW");
        } else {
            resultLabel.setText("YOU LOSE");
        }

        hitButton.setDisable(true);
        standButton.setDisable(true);

        // Show all the dealer's cards
        dealerCardsBox.getChildren().clear();
        for (Card card : dealer.getHand()) {
            dealerCardsBox.getChildren().add(createCardImageView(card));
        }
    }

    public void onReset() {
        resetGame(); // Restart the game
    }
}
