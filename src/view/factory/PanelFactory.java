package view.factory;

import engine.GameEngine;
import model.GameModel;
import view.*;

/**
 * Factory for creating and initializing game panels.
 * Separates panel creation concerns from window logic.
 */
public class PanelFactory {

    /**
     * Container for all game panels created by the factory.
     */
    public static class PanelBundle {
        /**
         * The game board panel displaying the map and routes.
         */
        public BoardPanel boardPanel;  // Non-final to allow board panel swapping

        /**
         * The side panel displaying scores and game status.
         */
        public final SidePanel sidePanel;

        /**
         * The hand panel displaying the current player's cards.
         */
        public final PlayerhandPanel handPanel;

        /**
         * The deck panel displaying face-up cards.
         */
        public final DeckPanel deckPanel;

        /**
         * The action panel containing player action buttons.
         */
        public final ActionPanel actionPanel;

        /**
         * Constructs a PanelBundle with all required panels.
         *
         * @param boardPanel the board panel
         * @param sidePanel the side panel
         * @param handPanel the hand panel
         * @param deckPanel the deck panel
         * @param actionPanel the action panel
         */
        public PanelBundle(BoardPanel boardPanel, SidePanel sidePanel, PlayerhandPanel handPanel,
                          DeckPanel deckPanel, ActionPanel actionPanel) {
            this.boardPanel = boardPanel;
            this.sidePanel = sidePanel;
            this.handPanel = handPanel;
            this.deckPanel = deckPanel;
            this.actionPanel = actionPanel;
        }
    }

    /**
     * Creates all game panels using the provided game model.
     *
     * @param model the game model for the panels
     * @return a PanelBundle containing all created panels
     */
    public static PanelBundle createPanels(GameModel model) {
        return new PanelBundle(
                new BoardPanel(model),
                new SidePanel(model),
                new PlayerhandPanel(model),
                new DeckPanel(model),
                new ActionPanel()
        );
    }

    /**
     * Registers all panels as listeners to the game engine events.
     *
     * @param engine the game engine source of events
     * @param panels the PanelBundle containing all panels to register
     */
    public static void registerListeners(GameEngine engine, PanelBundle panels) {
        engine.addListener(panels.sidePanel);
        engine.addListener(panels.handPanel);
        engine.addListener(panels.boardPanel);
        engine.addListener(panels.deckPanel);
    }
}


