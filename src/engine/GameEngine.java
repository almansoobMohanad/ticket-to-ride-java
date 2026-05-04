package engine;

import actions.*;
import controller.GameListener;
import model.GameModel;
import player.Player;

import java.util.ArrayList;
import java.util.List; // used for listeners

/**
 * Orchestrates the flow of the game.
 * Manages turns, delegates action execution, checks win conditions,
 * and notifies listeners when game state changes.
 */
public class GameEngine {
    private final GameModel model;
    private final List<GameListener> listeners = new ArrayList<>();

    private boolean gameRunning       = false;
    private int     cardsDrawnThisTurn = 0;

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

    private void calculateFinalScores() {
        List<Player> players = model.getPlayers();

        Scoring.applyLongestRouteBonus(players, model.getGameMap());

        for (Player player : players) {
            int finalScore = Scoring.calculateFinalScore(player, model.getGameMap());
            player.updateScore(finalScore);
        }
    }

    // --- Action execution ---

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

    // --- Card drawing ---

    public void drawFaceUpCard(int index) throws Exception {
        if (!gameRunning) throw new Exception("Game is not running.");

        DrawTrainFaceUpAction action =
                new DrawTrainFaceUpAction(
                        model.getCurrentPlayer(),
                        model.getFaceUpPile(),
                        index,
                        cardsDrawnThisTurn == 1);
        action.validate();
        action.execute();

        cardsDrawnThisTurn++;
        notifyMoveMade();

        if (action.wasLocomotive() || cardsDrawnThisTurn >= 2) {
            advanceTurn();
        }
    }

    public void drawFaceDownCard() throws Exception {
        if (!gameRunning) throw new Exception("Game is not running.");

        DrawTrainFaceDownAction action = new DrawTrainFaceDownAction(
                model.getCurrentPlayer(), model.getTrainCardDeck());
        action.validate();
        action.execute();

        cardsDrawnThisTurn++;
        notifyMoveMade();

        if (cardsDrawnThisTurn >= 2) {
            advanceTurn();
        }
    }

    public int getCardsDrawnThisTurn() {
        return cardsDrawnThisTurn;
    }

    // --- Initial train card deal ---

    public void dealInitialTrainCards(player.Player p, int count) throws Exception {
        for (int i = 0; i < count; i++) {
            DrawTrainFaceDownAction action = new DrawTrainFaceDownAction(p, model.getTrainCardDeck());
            action.validate();
            action.execute();
        }
    }

    // --- Destination card drawing ---

    private cards.DestinationCard drawDestinationCard(player.Player p) throws Exception {
        DrawDestinationAction action = new DrawDestinationAction(p, model.getDestinationDeck());
        action.validate();
        action.execute();
        notifyMoveMade();
        return action.getDrawnCard();
    }

    public java.util.List<cards.DestinationCard> drawDestinationCards(player.Player p, int count) throws Exception {
        java.util.List<cards.DestinationCard> drawn = new java.util.ArrayList<>();
        for (int i = 0; i < count; i++) {
            drawn.add(drawDestinationCard(p)); // draw one card at a time via action
        }
        return drawn;
    }

    // --- Destination card finalisation ---

    public void finalizeInitialDeal(player.Player player,
                                    java.util.List<cards.DestinationCard> toDiscard) {
        discardDestinationCards(player, toDiscard);
        // no advanceTurn() — initial deal is not a player's turn
    }

    public void finalizeDestinationDraw(player.Player player,
                                        java.util.List<cards.DestinationCard> toDiscard) {
        discardDestinationCards(player, toDiscard);
        advanceTurn();
    }

    private void discardDestinationCards(player.Player player,
                                         java.util.List<cards.DestinationCard> toDiscard) {
        for (cards.DestinationCard card : toDiscard) {
            player.removeDestCard(card);
            model.getDestinationDeck().addCard(card); // returned cards always go to bottom of deck
        }
    }

    // --- Turn management ---

    private void advanceTurn() {
        cardsDrawnThisTurn = 0;
        model.advanceTurn();
        playerTurn();
    }

    public int getCurrentPlayerIndex() {
        return model.getCurrentPlayerIndex();
    }

    public GameModel getModel() {
        return model;
    }

    public player.Player getCurrentPlayer() {
        return model.getCurrentPlayer();
    }

    public java.util.List<player.Player> getPlayers() {
        return model.getPlayers();
    }

    public String getCurrentPlayerName() {
        return model.getCurrentPlayerName();
    }

    public cards.TrainCardDeck getTrainCardDeck() {
        return model.getTrainCardDeck();
    }

    // --- Game over condition ---

    private boolean checkGameOver() {
        // Placeholder — teammates will wire in real Player train count
        // TTR ends when a player has 2 or fewer trains left

        Player currentPlayer = model.getCurrentPlayer();

        return currentPlayer.getTrainCarPieces() <= 2;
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