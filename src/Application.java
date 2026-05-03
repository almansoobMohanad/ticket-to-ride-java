import controller.GameController;
import engine.GameEngine;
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
            GameModel model       = new GameModel();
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
