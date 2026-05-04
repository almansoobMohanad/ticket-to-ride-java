package model;

import cards.DestinationCardProvider;
import cards.DestinationDeck;
import cards.FaceUpPile;
import cards.TrainCardDeck;
import map.GameMap;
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

    /**
     * Constructs the game model for the provided map and destination card provider.
     *
     * @param gameMap the game map used for the current game
     * @param destCards provider used to create the destination deck
     */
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

    /**
     * Returns the current game map.
     *
     * @return the game map instance
     */
    public GameMap getGameMap() {
        return gameMap;
    }

    /**
     * Returns the list of routes defined on the game map.
     *
     * @return the current route list
     */
    public ArrayList<Route> getRoutes() {
        return gameMap.getRoutes();
    }

    /**
     * Returns the list of cities defined on the game map.
     *
     * @return the current city list
     */
    public ArrayList<City> getCities() {
        return gameMap.getCities();
    }

    // --- Players ---

    /**
     * Returns an unmodifiable list of players participating in the game.
     *
     * @return the game players
     */
    public List<Player> getPlayers() {
        return Collections.unmodifiableList(players);
    }

    /**
     * Returns the active player for the current turn.
     *
     * @return the current player
     */
    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    /**
     * Returns the index of the currently active player.
     *
     * @return the current player index
     */
    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    /**
     * Advances the turn to the next player in the player list.
     * Wraps around to the first player when the end is reached.
     */
    public void advanceTurn() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    /**
     * Returns the display name for the current player.
     *
     * @return the current player's display name
     */
    public String getCurrentPlayerName() {
        return "Player " + getCurrentPlayer().getPlayerNo();
    }

    /**
     * Returns the score of the current player.
     *
     * @return the current player's score
     */
    public int getCurrentPlayerScore() {
        return getCurrentPlayer().getScore();
    }

    // --- Train Card Deck ---

    /**
     * Returns the train card deck used by the game.
     *
     * @return the train card deck
     */
    public TrainCardDeck getTrainCardDeck() {
        return trainCardDeck;
    }

    /**
     * Returns the face-up pile backed by the train card deck.
     *
     * @return the face-up pile instance
     */
    public FaceUpPile getFaceUpPile() {
        return faceUpPile;
    }

    // --- Destination Ticket Deck ---

    /**
     * Returns the destination ticket deck used by the game.
     *
     * @return the destination deck
     */
    public DestinationDeck getDestinationDeck() {
        return destinationDeck;
    }
} 