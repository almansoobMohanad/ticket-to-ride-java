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

    public void dealInitialTrainCards(Player p, int count) throws Exception {
        for (int i = 0; i < count; i++) {
            DrawTrainFaceDownAction action = new DrawTrainFaceDownAction(p, model.getTrainCardDeck());
            action.validate();
            action.execute();
        }
    }

    // --- Destination card drawing ---

    private DestinationCard drawDestinationCard(Player p) throws Exception {
        DrawDestinationAction action = new DrawDestinationAction(p, model.getDestinationDeck());
        action.validate();
        action.execute();
        notifyMoveMade();
        return action.getDrawnCard();
    }

    public List<DestinationCard> drawDestinationCards(Player p, int count) throws Exception {
        List<DestinationCard> drawn = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            drawn.add(drawDestinationCard(p));
        }
        return drawn;
    }

    // --- Destination card finalisation ---

    public void finalizeInitialDeal(Player player, List<DestinationCard> toDiscard) {
        discardDestinationCards(player, toDiscard);
        // no advanceTurn() — initial deal is not a player's turn
    }

    public void finalizeDestinationDraw(Player player, List<DestinationCard> toDiscard) {
        discardDestinationCards(player, toDiscard);
        advanceTurn();
    }

    private void discardDestinationCards(Player player, List<DestinationCard> toDiscard) {
        for (DestinationCard card : toDiscard) {
            player.removeDestCard(card);
            model.getDestinationDeck().addCard(card);
        }
    }

    // --- Turn management ---

    private void advanceTurn() {
        cardsDrawnThisTurn = 0;
        model.advanceTurn();
        playerTurn();
    }

    public int getCardsDrawnThisTurn() {
        return cardsDrawnThisTurn;
    }

    public int getCurrentPlayerIndex() {
        return model.getCurrentPlayerIndex();
    }

    public GameModel getModel() {
        return model;
    }

    public Player getCurrentPlayer() {
        return model.getCurrentPlayer();
    }

    public List<Player> getPlayers() {
        return model.getPlayers();
    }

    public String getCurrentPlayerName() {
        return model.getCurrentPlayerName();
    }

    public TrainCardDeck getTrainCardDeck() {
        return model.getTrainCardDeck();
    }

    // --- Game over condition ---

    private boolean checkGameOver() {
        return model.getCurrentPlayer().getTrainCarPieces() <= 2;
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