package player;

import cards.DestinationCard;
import cards.TrainCard;
import java.util.ArrayList;

public class Player {
    private int trainCarPieces;
    private int playerNo;
    private ArrayList<TrainCard> trainCards;
    private ArrayList<DestinationCard> destCards;
    private int score;
    private PlayerColor playerColour;

    public Player(int playerNo, PlayerColor playerColour) {
        this.playerNo = playerNo;
        this.playerColour = playerColour;
        this.trainCarPieces = 45; // Assuming each player starts with 45 train car pieces
        this.score = 0; // Initial score
        this.trainCards = new ArrayList<>();
        this.destCards = new ArrayList<>();
    }

    // getter methods for player attributes
    public int getTrainCarPieces() {
        return trainCarPieces;
    }

    public int getPlayerNo() {
        return playerNo;
    }

    public ArrayList<TrainCard> getTrainCards() {
        return trainCards;
    }

    public ArrayList<DestinationCard> getDestCards() {
        return destCards;
    }

    public int getScore() {
        return score;
    }

    public PlayerColor getPlayerColour() {
        return playerColour;
    }

    // methods to update player attributes
    public void addTrainCard(TrainCard card) {
        trainCards.add(card);
    }

    public void addDestCard(DestinationCard card) {
        destCards.add(card);
    }

    public void updateScore(int points) {
        score += points;
    }

    public void removeTrainCard(TrainCard card) {
        trainCards.remove(card);
    }

    public void removeDestCard(DestinationCard card) {
        destCards.remove(card);
    }

    public void updateTrainCarPieces(int amount) {
        trainCarPieces -= amount;
    }
}
