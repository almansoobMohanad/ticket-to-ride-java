package controller;

import actions.CardSelectionStrategy;
import actions.ClaimRoute;
import actions.ColourRouteStrategy;
import actions.DrawTrainFaceDownAction;
import actions.DrawTrainFaceUpAction;
import actions.GreyRouteStrategy;
import cards.CardType;
import cards.DestinationCard;
import engine.GameEngine;
import map.Route;
import player.Player;
import view.GameWindow;

import javax.swing.*;
import java.util.List;

/**
 * Bridges user input from the view to the engine.
 * Receives interactions from view.GameWindow, passes them to engine.GameEngine,
 * and instructs the view to refresh when game state changes.
 */
public class GameController implements GameListener {
    private final GameEngine engine;
    private final GameWindow view;

    private final int INITIAL_TRAIN_CARD_SIZE = 4;
    private final int INTITIAL_DESTINATION_CARD_SIZE = 3;

    public GameController(GameEngine engine, GameWindow view) {
        this.engine = engine;
        this.view   = view;
        this.engine.addListener(this);
    }

    // --- GameListener — called by engine after state changes ---

    @Override
    public void onGameStarted() {
        view.refresh();
    }

    @Override
    public void onMoveMade() {
        view.refresh();
    }

    @Override
    public void onTurnChanged() {
        view.refresh();
        view.resetTurnUI();
    }

    @Override
    public void onGameOver() {
        view.showGameOver(engine.getCurrentPlayerName());
    }

    /**
     * Called once before the game starts to deal 3 destination cards to each player.
     */
    public void handleInitialDeal() {
        for (Player p : engine.getPlayers()) {
            try {
                engine.dealInitialTrainCards(p, INITIAL_TRAIN_CARD_SIZE);
                List<DestinationCard> drawn = engine.drawDestinationCards(p, INTITIAL_DESTINATION_CARD_SIZE);
                if (!drawn.isEmpty()) {
                    List<DestinationCard> toDiscard = view.showDestinationCardDialog(drawn, 2);
                    engine.finalizeInitialDeal(p, toDiscard);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    public void onDrawCardButtonPressed() {
        view.enableCardDrawing();
    }

    public void onClaimRouteButtonPressed() {
        JOptionPane.showMessageDialog(null, "Click a route to claim it.");
        view.applyClaimRouteMode();
    }

    public void onDrawTicketButtonPressed() {
        view.enableCardDrawing();
        Player current = engine.getCurrentPlayer();
        try {
            List<DestinationCard> drawn = engine.drawDestinationCards(current, 3);
            if (drawn.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No destination cards remaining.", "Empty Deck", JOptionPane.WARNING_MESSAGE);
                return;
            }
            List<DestinationCard> toDiscard = view.showDestinationCardDialog(drawn, 1);
            engine.finalizeDestinationDraw(current, toDiscard);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void onFaceUpCardClicked(int index) {
        try {
            DrawTrainFaceUpAction action = new DrawTrainFaceUpAction(
                    engine.getCurrentPlayer(),
                    engine.getModel().getFaceUpPile(),
                    index,
                    engine.getCardsDrawnThisTurn() == 1);
            engine.executeDrawFaceUp(action);
            if (engine.getCardsDrawnThisTurn() == 0) {
                view.resetTurnUI();
            } else {
                view.setSecondDraw();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Invalid Draw", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void onDrawFromDeckClicked() {
        try {
            DrawTrainFaceDownAction action = new DrawTrainFaceDownAction(
                    engine.getCurrentPlayer(),
                    engine.getModel().getTrainCardDeck());
            engine.executeDrawFaceDown(action);
            if (engine.getCardsDrawnThisTurn() == 0) {
                view.resetTurnUI();
            } else {
                view.setSecondDraw();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Invalid Draw", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void onRouteClicked(Route route) {
        if (route.isClaimed()) {
            JOptionPane.showMessageDialog(null, "This route is already claimed.", "Invalid Move", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Player current = engine.getCurrentPlayer();
        int distance = route.getDistance();
        CardSelectionStrategy strategy;

        if (route.getColour().isWild()) {
            List<CardType> affordableColours = GreyRouteStrategy.affordableColours(current, distance);
            if (affordableColours.isEmpty()) {
                JOptionPane.showMessageDialog(null, "You don't have enough cards to claim this grey route.", "Invalid Move", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Object chosen = JOptionPane.showInputDialog(null,
                    "Choose a colour to claim this grey route (length: " + distance + "):",
                    "Grey Route — Choose Colour", JOptionPane.QUESTION_MESSAGE,
                    null, affordableColours.toArray(), affordableColours.get(0));
            if (chosen == null) return;
            strategy = new GreyRouteStrategy((CardType) chosen);
        } else {
            strategy = new ColourRouteStrategy();
        }

        try {
            engine.executeAction(new ClaimRoute(current, route, strategy, engine.getTrainCardDeck()));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Invalid Move", JOptionPane.WARNING_MESSAGE);
        }
    }
}