package view.handlers;

import controller.GameController;

/**
 * Handles mouse interactions for the deck panel.
 * Separated for better testability and modularity.
 */
public class DeckMouseHandler {
    private final GameController controller;

    public DeckMouseHandler(GameController controller) {
        this.controller = controller;
    }

    public void handleFaceUpCardClick(int index, boolean interactive) {
        if (interactive && controller != null) {
            controller.onFaceUpCardClicked(index);
        }
    }

    public void handleDrawFromDeckClick() {
        if (controller != null) {
            controller.onDrawFromDeckClicked();
        }
    }
}
