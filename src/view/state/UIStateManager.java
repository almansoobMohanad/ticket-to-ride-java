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

    public UIStateManager(BoardPanel boardPanel, DeckPanel deckPanel, ActionPanel actionPanel) {
        this.boardPanel = boardPanel;
        this.deckPanel = deckPanel;
        this.actionPanel = actionPanel;
    }

    /** Enters claim route mode: board waits for route click. */
    public void enableClaimRouteMode() {
        boardPanel.applyClaimRouteMode();
    }

    /** Enters card-drawing mode: deck becomes interactive, action buttons lock. */
    public void enableCardDrawing() {
        actionPanel.setAllEnabled(false);
        deckPanel.setInteractive(true, false);
    }

    /** Marks this as the second draw: face-up locomotives are dimmed. */
    public void enableSecondCardDraw() {
        deckPanel.setInteractive(true, true);
    }

    /** Exits card-drawing mode: action buttons re-enabled, deck locked. */
    public void resetToDefaultState() {
        actionPanel.setAllEnabled(true);
        deckPanel.setInteractive(false, false);
    }

    public void setBoardPanel(BoardPanel boardPanel) {
        this.boardPanel = boardPanel;
    }
}


