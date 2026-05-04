package view.dialogs;

import cards.DestinationCard;

import javax.swing.*;
import java.util.List;

/**
 * Handles dialog operations for the game window.
 * Separates dialog concerns from window logic.
 */
public class DialogService {

    /**
     * Displays a game-over dialog showing the winner.
     *
     * @param parent the parent frame for the dialog
     * @param winnerName the name of the winning player
     */
    public void showGameOver(JFrame parent, String winnerName) {
        JOptionPane.showMessageDialog(
                parent,
                winnerName + " wins!",
                "Game Over",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    /**
     * Shows a checkbox dialog for selecting which destination tickets to discard.
     *
     * @param parent the parent frame for the dialog
     * @param drawn the destination cards just drawn
     * @param minKeep the minimum number of cards the player must keep
     * @return a list of cards the player chose to discard
     */
    public List<DestinationCard> showDestinationCardDialog(JFrame parent, List<DestinationCard> drawn, int minKeep) {
        return DestinationCardDialog.show(parent, drawn, minKeep);
    }
}

