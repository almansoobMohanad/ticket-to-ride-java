import javax.swing.*;

/**
 * Application entry point for Dice Roller Game
 * Initializes and starts the game
 */
public class SimpleGame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DiceGame game = new DiceGame();
            GameWindow window = new GameWindow(game);
            window.display();
        });
    }
}
