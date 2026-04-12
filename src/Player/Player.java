package Player;

import Cards.Card;
import java.util.ArrayList;

public class Player {
    private int trainCarPieces;
    private int playerNo;
    private ArrayList<Card> trainCards;
    private ArrayList<Card> destinationCards;
    private int score;
    private Colour playerColour;

    public Player(int playerNo, Colour playerColour) {
        this.playerNo = playerNo;
        this.playerColour = playerColour;
        this.trainCarPieces = 45; // Assuming each player starts with 45 train car pieces
        this.score = 0; // Initial score
        this.trainCards = new ArrayList<>();
        this.destinationCards = new ArrayList<>();
    }

    // getter methods for player attributes
    public int getTrainCarPieces() {
        return trainCarPieces;
    }

    public int getPlayerNo() {
        return playerNo;
    }

    public ArrayList<Card> getTrainCards() {
        return trainCards;
    }

    public ArrayList<Card> getDestinationCards() {
        return destinationCards;
    }

    public int getScore() {
        return score;
    }

    public Colour getPlayerColour() {
        return playerColour;
    }

    // methods to update player attributes
    public void addTrainCard(Card card) {
        trainCards.add(card);
    }

    public void addDestinationCard(Card card) {
        destinationCards.add(card);
    }

    public void updateScore(int points) {
        score += points;
    }

    public void removeTrainCard(Card card) {
        trainCards.remove(card);
    }

    public void updateTrainCarPieces(int amount) {
        trainCarPieces -= amount;
    }
}
