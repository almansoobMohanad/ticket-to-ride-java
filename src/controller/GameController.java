package controller;

import actions.Action;
import actions.ClaimRoute;
import engine.GameEngine;
import map.Route;
import player.Player;
import view.GameWindow;

import javax.swing.JOptionPane;

/**
 * Bridges user input from the view to the engine.
 * Receives interactions from view.GameWindow, passes them to engine.GameEngine,
 * and instructs the view to refresh when game state changes.
 */
public class GameController implements GameListener {
    private final GameEngine engine;
    private final GameWindow view;

    public GameController(GameEngine engine, GameWindow view) {
        this.engine = engine;
        this.view   = view;
        this.engine.addListener(this);
    }

    // --- controller.GameListener — called by engine after state changes ---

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
        view.showGameOver(engine.getModel().getCurrentPlayerName());
    }

    public void onDrawCardButtonPressed() {
        view.enableCardDrawing();
    }

    public void onClaimRouteButtonPressed() { /* prompt player to select route */ }
    public void onDrawTicketButtonPressed() { /* draw destination tickets */ }

    public void onFaceUpCardClicked(int index) {
        try {
            engine.drawFaceUpCard(index);
            int drawn = engine.getCardsDrawnThisTurn();
            if (drawn == 0) {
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
            engine.drawFaceDownCard();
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
        try {
            engine.executeAction(new ClaimRoute(engine.getModel().getCurrentPlayer(), route));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Invalid Move", JOptionPane.WARNING_MESSAGE);
        }
    }
}