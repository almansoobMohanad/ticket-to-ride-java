package view.handlers;

import controller.GameController;

/**
 * Handles mouse interactions for the deck panel.
 * Separated for better testability and modularity.
 */
public class DeckMouseHandler {
    private final GameController controller;

    /**
     * Constructs a deck mouse handler with the provided controller.
     *
     * @param controller the GameController to receive click events
     */
    public DeckMouseHandler(GameController controller) {
        this.controller = controller;
    }

    /**
     * Handles a click on a face-up card slot if interactive mode is enabled.
     *
     * @param index the index of the clicked face-up card (0-4)
     * @param interactive whether the face-up cards are interactive
     */
    public void handleFaceUpCardClick(int index, boolean interactive) {
        if (interactive && controller != null) {
            controller.onFaceUpCardClicked(index);
        }
    }

    /**
     * Handles a click on the draw-from-deck button.
     */
    public void handleDrawFromDeckClick() {
        if (controller != null) {
            controller.onDrawFromDeckClicked();
        }
    }
}
