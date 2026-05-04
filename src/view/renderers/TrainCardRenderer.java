package view.renderers;

import cards.TrainCard;

import javax.swing.*;
import java.awt.*;

/**
 * Handles rendering of train cards into JPanel slots.
 * Separated for better testability and modularity.
 */
public class TrainCardRenderer {

    public void renderSlot(JPanel slot, TrainCard card, boolean interactive, boolean secondDraw) {
        slot.removeAll();
        if (card == null) {
            renderEmptySlot(slot);
        } else {
            renderCardSlot(slot, card, interactive, secondDraw);
        }
        slot.revalidate();
        slot.repaint();
    }

    private void renderEmptySlot(JPanel slot) {
        slot.setBackground(Color.DARK_GRAY);
        slot.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        JLabel lbl = new JLabel("Empty", SwingConstants.CENTER);
        lbl.setForeground(Color.GRAY);
        lbl.setFont(new Font("Arial", Font.PLAIN, 9));
        slot.add(lbl, BorderLayout.CENTER);
    }

    private void renderCardSlot(JPanel slot, TrainCard card, boolean interactive, boolean secondDraw) {
        boolean isLoco = card.getType().isLocomotive();
        boolean dimmed = secondDraw && isLoco;
        Color baseColor = card.getType().getColor().toAwtColor();

        slot.setBackground(dimmed ? Color.DARK_GRAY : baseColor);
        slot.setBorder(interactive && !dimmed
                ? BorderFactory.createLineBorder(Color.YELLOW, 2)
                : BorderFactory.createLineBorder(Color.WHITE, 1));

        JLabel lbl = new JLabel(card.getType().getName(), SwingConstants.CENTER);
        lbl.setForeground(dimmed ? Color.GRAY : Color.WHITE);
        lbl.setFont(new Font("Arial", Font.BOLD, 9));
        slot.add(lbl, BorderLayout.CENTER);
    }
}
