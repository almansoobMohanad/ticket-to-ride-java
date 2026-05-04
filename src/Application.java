import cards.DestinationCardProvider;
import cards.LondonDestinationCards;
import controller.GameController;
import engine.GameEngine;
import map.GameMap;
import map.LondonGameMap;
import model.GameModel;
import view.GameWindow;

import javax.swing.*;


/**
 * Entry point for the Ticket to Ride application.
 * Responsible for bootstrapping the application in the correct order.
 *
 * Author: Mohanad
 */
public class Application {
    /**
     * Main entry point for the application.
     * Initializes the game components (map, deck, model, engine) and sets up the GUI,
     * then starts the game on the Swing event dispatch thread.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameMap londonMap = new LondonGameMap();
            DestinationCardProvider londonDeck = new LondonDestinationCards();
            GameModel model       = new GameModel(londonMap, londonDeck);
            GameEngine engine     = new GameEngine(model);
            GameWindow window     = new GameWindow(engine);
            GameController controller = new GameController(engine, window);

            window.setController(controller);
            window.setVisible(true);

            //to initialise the first destination ticket
            controller.handleInitialDeal();
            engine.startGame();
        });
    }
}
