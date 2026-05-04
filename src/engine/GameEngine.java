package engine;

import actions.Action;
import actions.DrawDestinationAction;
import actions.DrawTrainFaceDownAction;
import actions.DrawTrainFaceUpAction;
import actions.Scoring;
import cards.DestinationCard;
import cards.TrainCardDeck;
import controller.GameListener;
import model.GameModel;
import player.Player;

import java.util.ArrayList;
import java.util.List;

/**
 * Orchestrates the flow of the game.
 * Manages turns, delegates action execution, checks win conditions,
 * and notifies listeners when game state changes.
 */
public class GameEngine {
    private final GameModel model;
    private final List<GameListener> listeners = new ArrayList<>();

    private boolean gameRunning        = false;
    private int     cardsDrawnThisTurn = 0;

    /**
     * Constructs a game engine using the provided game model.
     *
     * @param model the game model containing state and data for the current game
     */
    public GameEngine(GameModel model) {
        this.model = model;
    }

    // --- Game lifecycle ---

    /**
     * Starts the game and notifies listeners that the game has begun.
     */
    public void startGame() {
        gameRunning = true;
        notifyGameStarted();
        playerTurn();
    }

    /**
     * Begins the current player's turn and notifies observers.
     * The remainder of the turn is driven by incoming actions.
     */
    public void playerTurn() {
        notifyTurnChanged();
        // Rest is driven by player input via executeAction()
        // We never block and wait here — Swing is event driven
    }

    /**
     * Ends the game and notifies listeners that the game is over.
     */
    public void endGame() {
        gameRunning = false;
        notifyGameOver();
    }

    /**
     * Returns whether the game is currently running.
     *
     * @return true if the game has started and not ended
     */
    public boolean isGameRunning() {
        return gameRunning;
    }

    /**
     * Calculates and applies final scores, including longest-route bonuses.
     */
    private void calculateFinalScores() {
        List<Player> players = model.getPlayers();
        Scoring.applyLongestRouteBonus(players, model.getGameMap());
        for (Player player : players) {
            int finalScore = Scoring.calculateFinalScore(player, model.getGameMap());
            player.updateScore(finalScore);
        }
    }

    // --- Action execution ---

    /**
     * Executes a general game action, validates it, and advances the game state.
     *
     * @param action the action to execute
     * @throws Exception if the action validation or execution fails
     */
    public void executeAction(Action action) throws Exception {
        if (!gameRunning) return;
        action.validate();
        action.execute();
        notifyMoveMade();
        if (checkGameOver()) {
            calculateFinalScores();
            endGame();
        } else {
            advanceTurn();
        }
    }

    /**
     * Executes a face-up train card draw action.
     *
     * @param action the draw face-up action
     * @throws Exception if the action is invalid or the game is not running
     */
    public void executeDrawFaceUp(DrawTrainFaceUpAction action) throws Exception {
        if (!gameRunning) throw new Exception("Game is not running.");
        action.validate();
        action.execute();
        cardsDrawnThisTurn++;
        notifyMoveMade();
        if (action.wasLocomotive() || cardsDrawnThisTurn >= 2) {
            advanceTurn();
        }
    }

    /**
     * Executes a face-down train card draw action.
     *
     * @param action the draw face-down action
     * @throws Exception if the action is invalid or the game is not running
     */
    public void executeDrawFaceDown(DrawTrainFaceDownAction action) throws Exception {
        if (!gameRunning) throw new Exception("Game is not running.");
        action.validate();
        action.execute();
        cardsDrawnThisTurn++;
        notifyMoveMade();
        if (cardsDrawnThisTurn >= 2) {
            advanceTurn();
        }
    }

    // --- Initial train card deal ---

    /**
     * Deals the initial train cards to a player before the game begins.
     *
     * @param p the player receiving cards
     * @param count the number of train cards to deal
     * @throws Exception if a draw action fails
     */
    public void dealInitialTrainCards(Player p, int count) throws Exception {
        for (int i = 0; i < count; i++) {
            DrawTrainFaceDownAction action = new DrawTrainFaceDownAction(p, model.getTrainCardDeck());
            action.validate();
            action.execute();
        }
    }

    // --- Destination card drawing ---

    /**
     * Draws a single destination card for a player.
     *
     * @param p the player drawing the card
     * @return the drawn destination card
     * @throws Exception if the draw action fails
     */
    private DestinationCard drawDestinationCard(Player p) throws Exception {
        DrawDestinationAction action = new DrawDestinationAction(p, model.getDestinationDeck());
        action.validate();
        action.execute();
        notifyMoveMade();
        return action.getDrawnCard();
    }

    /**
     * Draws the specified number of destination cards for a player.
     *
     * @param p the player drawing destination cards
     * @param count the number of destination cards to draw
     * @return the list of drawn destination cards
     * @throws Exception if any draw action fails
     */
    public List<DestinationCard> drawDestinationCards(Player p, int count) throws Exception {
        List<DestinationCard> drawn = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            drawn.add(drawDestinationCard(p));
        }
        return drawn;
    }

    // --- Destination card finalisation ---

    /**
     * Finalizes the initial destination card deal for a player.
     * Discards any cards the player chose not to keep.
     *
     * @param player the player finalizing their initial deal
     * @param toDiscard the destination cards to discard
     */
    public void finalizeInitialDeal(Player player, List<DestinationCard> toDiscard) {
        discardDestinationCards(player, toDiscard);
        // no advanceTurn() — initial deal is not a player's turn
    }

    /**
     * Finalizes a destination draw during play and advances the turn.
     *
     * @param player the player drawing destination cards
     * @param toDiscard the destination cards to discard
     */
    public void finalizeDestinationDraw(Player player, List<DestinationCard> toDiscard) {
        discardDestinationCards(player, toDiscard);
        advanceTurn();
    }

    /**
     * Discards the specified destination cards and returns them to the destination deck.
     *
     * @param player the owner of the cards being discarded
     * @param toDiscard the cards to discard
     */
    private void discardDestinationCards(Player player, List<DestinationCard> toDiscard) {
        for (DestinationCard card : toDiscard) {
            player.removeDestCard(card);
            model.getDestinationDeck().addCard(card);
        }
    }

    // --- Turn management ---

    /**
     * Advances to the next player's turn and resets the draw state.
     */
    private void advanceTurn() {
        cardsDrawnThisTurn = 0;
        model.advanceTurn();
        playerTurn();
    }

    /**
     * Returns how many cards the current player has drawn this turn.
     *
     * @return the number of cards drawn this turn
     */
    public int getCardsDrawnThisTurn() {
        return cardsDrawnThisTurn;
    }

    /**
     * Returns the index of the current active player.
     *
     * @return the current player index
     */
    public int getCurrentPlayerIndex() {
        return model.getCurrentPlayerIndex();
    }

    /**
     * Returns the underlying game model.
     *
     * @return the game model
     */
    public GameModel getModel() {
        return model;
    }

    /**
     * Returns the current active player.
     *
     * @return the current player
     */
    public Player getCurrentPlayer() {
        return model.getCurrentPlayer();
    }

    /**
     * Returns the list of players in the game.
     *
     * @return the game players
     */
    public List<Player> getPlayers() {
        return model.getPlayers();
    }

    /**
     * Returns the display name of the current player.
     *
     * @return the current player's name
     */
    public String getCurrentPlayerName() {
        return model.getCurrentPlayerName();
    }

    /**
     * Returns the train card deck used by the game.
     *
     * @return the train card deck
     */
    public TrainCardDeck getTrainCardDeck() {
        return model.getTrainCardDeck();
    }

    // --- Game over condition ---

    /**
     * Checks whether the game has reached the end condition.
     *
     * @return true if the current player has two or fewer train cars remaining
     */
    private boolean checkGameOver() {
        return model.getCurrentPlayer().getTrainCarPieces() <= 2;
    }

    // --- Observer pattern ---

    /**
     * Registers a listener to receive game state notifications.
     *
     * @param listener the listener to register
     */
    public void addListener(GameListener listener) {
        listeners.add(listener);
    }

    /**
     * Notifies registered listeners that the game has started.
     */
    private void notifyGameStarted() {
        listeners.forEach(GameListener::onGameStarted);
    }

    /**
     * Notifies registered listeners that a move has been made.
     */
    private void notifyMoveMade() {
        listeners.forEach(GameListener::onMoveMade);
    }

    /**
     * Notifies registered listeners that the turn has changed.
     */
    private void notifyTurnChanged() {
        listeners.forEach(GameListener::onTurnChanged);
    }

    /**
     * Notifies registered listeners that the game is over.
     */
    private void notifyGameOver() {
        listeners.forEach(GameListener::onGameOver);
    }
}