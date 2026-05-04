package view.dialogs;

import cards.DestinationCard;

import javax.swing.*;
import java.util.List;

/**
 * Handles dialog operations for the game window.
 * Separates dialog concerns from window logic.
 */
public class DialogService {

    public void showGameOver(JFrame parent, String winnerName) {
        JOptionPane.showMessageDialog(
                parent,
                winnerName + " wins!",
                "Game Over",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public List<DestinationCard> showDestinationCardDialog(JFrame parent, List<DestinationCard> drawn, int minKeep) {
        return DestinationCardDialog.show(parent, drawn, minKeep);
    }
}

