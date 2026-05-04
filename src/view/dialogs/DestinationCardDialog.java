package view.dialogs;

import cards.DestinationCard;

import javax.swing.*;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Dialog for the player to choose which destination tickets to keep or discard.
 */
public class DestinationCardDialog {

    private DestinationCardDialog() {}

    /**
     * Shows a checkbox dialog and returns the cards the player chose to discard.
     * The player must keep at least minKeep cards, and is prompted to try again if they don't.
     *
     * @param parent   parent component for the dialog
     * @param drawn    cards just drawn
     * @param minKeep  minimum number the player must keep
     * @return list of cards the player chose to discard
     */
    public static List<DestinationCard> show(java.awt.Component parent, List<DestinationCard> drawn, int minKeep) {
        JCheckBox[] boxes = new JCheckBox[drawn.size()];
        JPanel panel = new JPanel(new GridLayout(drawn.size() + 1, 1, 5, 5));
        panel.add(new JLabel("Keep at least " + minKeep + " destination ticket" + (minKeep > 1 ? "s" : "") + ":"));
        for (int i = 0; i < drawn.size(); i++) {
            boxes[i] = new JCheckBox(drawn.get(i).toString());
            boxes[i].setSelected(true);
            panel.add(boxes[i]);
        }

        while (true) {
            JOptionPane.showConfirmDialog(parent, panel, "Draw Destination Tickets", JOptionPane.DEFAULT_OPTION);
            long kept = Arrays.stream(boxes).filter(JCheckBox::isSelected).count();
            if (kept >= minKeep) {
                List<DestinationCard> toDiscard = new ArrayList<>();
                for (int i = 0; i < drawn.size(); i++) {
                    if (!boxes[i].isSelected()) toDiscard.add(drawn.get(i));
                }
                return toDiscard;
            }
            JOptionPane.showMessageDialog(parent,
                    "You must keep at least " + minKeep + " card" + (minKeep > 1 ? "s" : "") + ".",
                    "Invalid", JOptionPane.WARNING_MESSAGE);
        }
    }
}
