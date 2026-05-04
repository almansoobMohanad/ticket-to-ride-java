package view.factory;

import engine.GameEngine;
import model.GameModel;
import view.*;

/**
 * Factory for creating and initializing game panels.
 * Separates panel creation concerns from window logic.
 */
public class PanelFactory {

    public static class PanelBundle {
        public BoardPanel boardPanel;  // Non-final to allow board panel swapping
        public final SidePanel sidePanel;
        public final PlayerhandPanel handPanel;
        public final DeckPanel deckPanel;
        public final ActionPanel actionPanel;

        public PanelBundle(BoardPanel boardPanel, SidePanel sidePanel, PlayerhandPanel handPanel,
                          DeckPanel deckPanel, ActionPanel actionPanel) {
            this.boardPanel = boardPanel;
            this.sidePanel = sidePanel;
            this.handPanel = handPanel;
            this.deckPanel = deckPanel;
            this.actionPanel = actionPanel;
        }
    }

    public static PanelBundle createPanels(GameModel model) {
        return new PanelBundle(
                new BoardPanel(model),
                new SidePanel(model),
                new PlayerhandPanel(model),
                new DeckPanel(model),
                new ActionPanel()
        );
    }

    public static void registerListeners(GameEngine engine, PanelBundle panels) {
        engine.addListener(panels.sidePanel);
        engine.addListener(panels.handPanel);
        engine.addListener(panels.boardPanel);
        engine.addListener(panels.deckPanel);
    }
}


