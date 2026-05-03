package model;

import cards.DestinationDeck;
import cards.TrainCardDeck;
import cards.FaceUpPile;
import map.GameMap;
import player.Player;
import player.PlayerColor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
// Collections still used for unmodifiableList on players

/**
 * Passive data container holding the complete state of the game.
 * Holds the map, decks, players, and turn state.
 * Contains NO game logic — that lives in engine.GameEngine.
 */
public class GameModel {

    private final GameMap gameMap;
    private final List<Player> players;
    private final TrainCardDeck trainCardDeck;
    private final DestinationDeck destinationDeck;
    private final FaceUpPile faceUpPile;

    private final int TOTAL_TRAIN_CARDS = 110; // 12 of each colour + 14 wilds
    private final int TOTAL_DESTINATION_CARDS = 30; // Arbitrary number for demo

    private int currentPlayerIndex;

    public GameModel() {
        this.gameMap            = new GameMap();
        this.players            = new ArrayList<>();
        this.trainCardDeck      = new TrainCardDeck(TOTAL_TRAIN_CARDS);
        this.destinationDeck    = new DestinationDeck(TOTAL_DESTINATION_CARDS);
        this.faceUpPile         = new FaceUpPile(trainCardDeck);
        this.currentPlayerIndex = 0;

        players.add(new Player(1, PlayerColor.RED));
        players.add(new Player(2, PlayerColor.BLUE));
    }

    // --- Map ---

    public GameMap getGameMap() {
        return gameMap;
    }

    public java.util.ArrayList<map.Route> getRoutes() {
        return gameMap.getRoutes();
    }

    public java.util.ArrayList<map.City> getCities() {
        return gameMap.getCities();
    }

    // --- Players ---

    public List<Player> getPlayers() {
        return Collections.unmodifiableList(players);
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    /** Advances turn to the next player, wrapping around. */
    public void advanceTurn() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    public String getCurrentPlayerName() {
        return "Player " + getCurrentPlayer().getPlayerNo();
    }

    public int getCurrentPlayerScore() {
        return getCurrentPlayer().getScore();
    }

    // --- Train Card Deck ---

    public TrainCardDeck getTrainCardDeck() {
        return trainCardDeck;
    }

    public FaceUpPile getFaceUpPile() {
        return faceUpPile;
    }




    // --- Destination Ticket Deck ---

    public DestinationDeck getDestinationDeck() {
        return destinationDeck;
    }

    // --- Game Phase ---


}