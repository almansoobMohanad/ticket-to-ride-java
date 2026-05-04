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
