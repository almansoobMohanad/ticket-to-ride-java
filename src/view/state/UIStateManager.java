package view.state;

import view.ActionPanel;
import view.BoardPanel;
import view.DeckPanel;

/**
 * Manages UI state transitions for game panels.
 * Separates UI state management from window logic.
 */
public class UIStateManager {
    private BoardPanel boardPanel;
    private final DeckPanel deckPanel;
    private final ActionPanel actionPanel;

    /**
     * Constructs a UI state manager with references to the game panels.
     *
     * @param boardPanel the board panel for route claiming
     * @param deckPanel the deck panel for card drawing
     * @param actionPanel the action panel containing buttons
     */
    public UIStateManager(BoardPanel boardPanel, DeckPanel deckPanel, ActionPanel actionPanel) {
        this.boardPanel = boardPanel;
        this.deckPanel = deckPanel;
        this.actionPanel = actionPanel;
    }

    /**
     * Enters claim route mode where the board awaits a route click.
     */
    public void enableClaimRouteMode() {
        boardPanel.applyClaimRouteMode();
    }

    /**
     * Enters card-drawing mode: the deck becomes interactive and action buttons lock.
     */
    public void enableCardDrawing() {
        actionPanel.setAllEnabled(false);
        deckPanel.setInteractive(true, false);
    }

    /**
     * Marks this as the second draw: face-up locomotives are dimmed and unavailable.
     */
    public void enableSecondCardDraw() {
        deckPanel.setInteractive(true, true);
    }

    /**
     * Exits card-drawing mode: action buttons are re-enabled and the deck locks.
     */
    public void resetToDefaultState() {
        actionPanel.setAllEnabled(true);
        deckPanel.setInteractive(false, false);
    }

    /**
     * Replaces the board panel reference.
     * Used when swapping between different board implementations.
     *
     * @param boardPanel the new board panel
     */
    public void setBoardPanel(BoardPanel boardPanel) {
        this.boardPanel = boardPanel;
    }
}


