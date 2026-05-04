package view;

import controller.GameController;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Contains the action buttons a player can use during their turn.
 * Forwards button clicks to GameController. No game logic here.
 */
public class ActionPanel extends JPanel {

    private final Map<String, JButton> buttons = new HashMap<>();
    private GameController controller;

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
        addButton("Draw Card", new Color(50, 100, 180), "drawCard");
        addButton("Claim Route", new Color(180, 60, 60), "claimRoute");
        addButton("Draw Tickets", new Color(60, 150, 80), "drawTicket");
    }

    /**
     * Add a button with action routing.
     */
    private void addButton(String label, Color color, String actionName) {
        JButton btn = createButton(label, color);
        btn.addActionListener(e -> handleAction(actionName));
        buttons.put(actionName, btn);
        add(btn);
    }

    /**
     * Route button clicks to controller methods.
     */
    private void handleAction(String actionName) {
        if (controller == null) return;

        switch (actionName) {
            case "drawCard" -> controller.onDrawCardButtonPressed();
            case "claimRoute" -> controller.onClaimRouteButtonPressed();
            case "drawTicket" -> controller.onDrawTicketButtonPressed();
        }
    }

    /**
     * Create styled button.
     */
    private JButton createButton(String text, Color color) {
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
        buttons.values().forEach(btn -> btn.setEnabled(enabled));
    }

    public void setButtonEnabled(String actionName, boolean enabled) {
        JButton btn = buttons.get(actionName);
        if (btn != null) btn.setEnabled(enabled);
    }

    public void setDrawCardEnabled(boolean enabled) { setButtonEnabled("drawCard", enabled); }
    public void setClaimRouteEnabled(boolean enabled) { setButtonEnabled("claimRoute", enabled); }
    public void setDrawTicketEnabled(boolean enabled) { setButtonEnabled("drawTicket", enabled); }
}
