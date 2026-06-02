package player;

import cards.CardType;
import cards.DestinationCard;
import cards.TrainCard;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Represents a player in the game, including their hand, destination cards,
 * score, remaining train pieces, and player colour.
 */
public class Player {
    private int trainCarPieces;
    private int playerNo;
    private ArrayList<TrainCard> trainCards;
    private ArrayList<DestinationCard> destCards;
    private int score;
    private PlayerColor playerColour;

    private final int MAX_CARS = 17;

    public  static final long INITIAL_TIME_MS = 15 * 60 * 1000L; // 15 minutes per player
    private long remainingTimeMs = INITIAL_TIME_MS;


    /**
     * Constructs a player with an initial supply of train cars and an empty hand.
     *
     * @param playerNo the player number
     * @param playerColour the colour assigned to this player
     */
    public Player(int playerNo, PlayerColor playerColour) {
        this.playerNo = playerNo;
        this.playerColour = playerColour;
        this.trainCarPieces = MAX_CARS; // Assuming each player starts with 45 train car pieces
        this.score = 0; // Initial score
        this.trainCards = new ArrayList<>();
        this.destCards = new ArrayList<>();
    }

    /**
     * Returns the number of train car pieces remaining for the player.
     *
     * @return the remaining train cars
     */
    public int getTrainCarPieces() {
        return trainCarPieces;
    }

    /**
     * Returns the player number.
     *
     * @return the player identifier
     */
    public int getPlayerNo() {
        return playerNo;
    }

    /**
     * Returns the train cards currently held by the player.
     *
     * @return the player's train card hand
     */
    public ArrayList<TrainCard> getTrainCards() {
        return trainCards;
    }

    /**
     * Returns the destination cards currently held by the player.
     *
     * @return the player's destination cards
     */
    public ArrayList<DestinationCard> getDestCards() {
        return destCards;
    }

    /**
     * Returns the player's current score.
     *
     * @return the player's score
     */
    public int getScore() {
        return score;
    }

    /**
     * Returns the player's assigned colour.
     *
     * @return the player colour
     */
    public PlayerColor getPlayerColour() {
        return playerColour;
    }

    /**
     * Returns the player's train cards grouped by type with their counts.
     * Keeps aggregation logic in the domain layer rather than in view classes.
     *
     * @return a map from card type to count, in insertion order
     */
    public Map<CardType, Integer> getTrainCardCounts() {
        Map<CardType, Integer> counts = new LinkedHashMap<>();
        for (TrainCard card : trainCards) {
            counts.merge(card.getType(), 1, Integer::sum);
        }
        return counts;
    }

    /**
     * Adds a train card to the player's hand.
     *
     * @param card the train card to add
     */
    public void addTrainCard(TrainCard card) {
        trainCards.add(card);
    }

    /**
     * Adds a destination card to the player's hand.
     *
     * @param card the destination card to add
     */
    public void addDestCard(DestinationCard card) {
        destCards.add(card);
    }

    /**
     * Updates the player's score by adding the specified points.
     *
     * @param points the points to add to the player's score
     */
    public void updateScore(int points) {
        score += points;
    }

    /**
     * Removes a train card from the player's hand.
     *
     * @param card the train card to remove
     */
    public void removeTrainCard(TrainCard card) {
        trainCards.remove(card);
    }

    /**
     * Removes a destination card from the player's hand.
     *
     * @param card the destination card to remove
     */
    public void removeDestCard(DestinationCard card) {
        destCards.remove(card);
    }

    /**
     * Reduces the player's available train car pieces by the given amount.
     *
     * @param amount the number of train cars to remove
     */
    public void updateTrainCarPieces(int amount) {
        trainCarPieces -= amount;
    }

    /**
     * Decrements the player's remaining thinking time, flooring at zero.
     *
     * @param ms milliseconds to subtract
     */
    public void decrementTime(long ms) {
        remainingTimeMs = Math.max(0, remainingTimeMs - ms);
    }

    /**
     * Returns the player's remaining thinking time in milliseconds.
     *
     * @return remaining time in ms
     */
    public long getRemainingTimeMs() {
        return remainingTimeMs;
    }

    /**
     * Returns true if this player's thinking time has run out.
     *
     * @return true when remaining time is zero
     */
    public boolean isTimeExpired() {
        return remainingTimeMs <= 0;
    }
} 
