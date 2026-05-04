package model;

import cards.DestinationCardProvider;
import cards.DestinationDeck;
import cards.FaceUpPile;
import cards.LondonDestinationCards;
import cards.TrainCardDeck;
import map.GameMap;
import map.LondonGameMap;
import map.City;
import map.Route;
import player.Player;
import player.PlayerColor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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

    private int currentPlayerIndex;

    public GameModel() {
        this(new LondonGameMap(), new LondonDestinationCards());
    }

    public GameModel(GameMap gameMap, DestinationCardProvider destCards) {
        this.gameMap            = gameMap;
        this.players            = new ArrayList<>();
        this.trainCardDeck      = new TrainCardDeck();
        this.destinationDeck    = new DestinationDeck(destCards.create(gameMap.getCityRepository()));
        this.faceUpPile         = new FaceUpPile(trainCardDeck);
        this.currentPlayerIndex = 0;

        players.add(new Player(1, PlayerColor.RED));
        players.add(new Player(2, PlayerColor.BLUE));
    }

    // --- Map ---

    public GameMap getGameMap() {
        return gameMap;
    }

    public ArrayList<Route> getRoutes() {
        return gameMap.getRoutes();
    }

    public ArrayList<City> getCities() {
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
}