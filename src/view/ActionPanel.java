package view;

import controller.GameController;

import javax.swing.*;
import java.awt.*;

/**
 * Contains the action buttons a player can use during their turn.
 * Forwards button clicks to GameController. No game logic here.
 */
public class ActionPanel extends JPanel {

    private GameController controller;

    private JButton drawCardBtn;
    private JButton claimRouteBtn;
    private JButton drawTicketBtn;

    public ActionPanel() {
        setPreferredSize(new Dimension(200, 150));
        setBackground(new Color(30, 30, 30));
        setLayout(new GridLayout(3, 1, 5, 5));
        setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        buildButtons();
    }

    public void setController(GameController controller) {
        this.controller = controller;
    }

    private void buildButtons() {
        drawCardBtn   = buildButton("Draw Card",   new Color(50, 100, 180));
        claimRouteBtn = buildButton("Claim Route", new Color(180, 60, 60));
        drawTicketBtn = buildButton("Draw Tickets",new Color(60, 150, 80));

        drawCardBtn.addActionListener(e -> {
            if (controller != null) controller.onDrawCardButtonPressed();
        });

        claimRouteBtn.addActionListener(e -> {
            if (controller != null) controller.onClaimRouteButtonPressed();
        });

        drawTicketBtn.addActionListener(e -> {
            if (controller != null) controller.onDrawTicketButtonPressed();
        });

        add(drawCardBtn);
        add(claimRouteBtn);
        add(drawTicketBtn);
    }

    private JButton buildButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public void setAllEnabled(boolean enabled) {
        drawCardBtn.setEnabled(enabled);
        claimRouteBtn.setEnabled(enabled);
        drawTicketBtn.setEnabled(enabled);
    }

    public void setDrawCardEnabled(boolean enabled)   { drawCardBtn.setEnabled(enabled); }
    public void setClaimRouteEnabled(boolean enabled) { claimRouteBtn.setEnabled(enabled); }
    public void setDrawTicketEnabled(boolean enabled) { drawTicketBtn.setEnabled(enabled); }
}
