import actions.Action;
import model.GameModel;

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

    private boolean gameRunning       = false;
    private int currentPlayerIndex    = 0;
    private static final int NUM_PLAYERS = 2;

    public GameEngine(GameModel model) {
        this.model = model;
    }

    // --- Game lifecycle ---

    public void startGame() {
        gameRunning = true;
        notifyGameStarted();
        playerTurn();
    }

    public void playerTurn() {
        notifyTurnChanged();
        // Rest is driven by player input via executeAction()
        // We never block and wait here — Swing is event driven
    }

    public void endGame() {
        gameRunning = false;
        notifyGameOver();
    }

    public boolean isGameRunning() {
        return gameRunning;
    }

    // --- Action execution ---

    public void executeAction(Action action) throws Exception {
        if (!gameRunning) return;

        action.validate();
        action.execute();

        notifyMoveMade();

        if (checkGameOver()) {
            endGame();
        } else {
            advanceTurn();
        }
    }

    // --- Turn management ---

    private void advanceTurn() {
        currentPlayerIndex = (currentPlayerIndex + 1) % NUM_PLAYERS;
        playerTurn();
    }

    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    public GameModel getModel() {
        return model;
    }

    // Placeholder — teammates will replace with real Player from GameModel
    public player.Player getCurrentPlayer() {
        return null;
    }

    // --- Game over condition ---

    private boolean checkGameOver() {
        // Placeholder — teammates will wire in real Player train count
        // TTR ends when a player has 2 or fewer trains left
        return false;
    }

    // --- Observer pattern ---

    public void addListener(GameListener listener) {
        listeners.add(listener);
    }

    public void removeListener(GameListener listener) {
        listeners.remove(listener);
    }

    private void notifyGameStarted() {
        listeners.forEach(GameListener::onGameStarted);
    }

    private void notifyMoveMade() {
        listeners.forEach(GameListener::onMoveMade);
    }

    private void notifyTurnChanged() {
        listeners.forEach(GameListener::onTurnChanged);
    }

    private void notifyGameOver() {
        listeners.forEach(GameListener::onGameOver);
    }
}