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

    /**
     * Constructs the action panel with pre-built buttons.
     */
    public ActionPanel() {
        setPreferredSize(new Dimension(200, 150));
        setBackground(new Color(30, 30, 30));
        setLayout(new GridLayout(3, 1, 5, 5));
        setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        buildButtons();
    }

    /**
     * Sets the controller that receives button clicks.
     *
     * @param controller the GameController to handle actions
     */
    public void setController(GameController controller) {
        this.controller = controller;
    }

    /**
     * Builds the action buttons with their event handlers.
     */
    private void buildButtons() {
        addButton("Draw Card", new Color(50, 100, 180), "drawCard");
        addButton("Claim Route", new Color(180, 60, 60), "claimRoute");
        addButton("Draw Tickets", new Color(60, 150, 80), "drawTicket");
    }

    /**
     * Adds a button with a label, color, and action routing.
     *
     * @param label the button label
     * @param color the button background colour
     * @param actionName the action identifier
     */
    private void addButton(String label, Color color, String actionName) {
        JButton btn = createButton(label, color);
        btn.addActionListener(e -> handleAction(actionName));
        buttons.put(actionName, btn);
        add(btn);
    }

    /**
     * Routes button clicks to the appropriate controller method.
     *
     * @param actionName the action identifier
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
     * Creates a styled button with the given text and colour.
     *
     * @param text the button label
     * @param color the button background colour
     * @return the created button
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

    /**
     * Enables or disables all action buttons.
     *
     * @param enabled whether buttons should be enabled
     */
    public void setAllEnabled(boolean enabled) {
        buttons.values().forEach(btn -> btn.setEnabled(enabled));
    }

    /**
     * Enables or disables a specific button by action name.
     *
     * @param actionName the identifier of the button to update
     * @param enabled whether the button should be enabled
     */
    public void setButtonEnabled(String actionName, boolean enabled) {
        JButton btn = buttons.get(actionName);
        if (btn != null) btn.setEnabled(enabled);
    }

    /**
     * Enables or disables the draw card button.
     *
     * @param enabled whether the button should be enabled
     */
    public void setDrawCardEnabled(boolean enabled) { setButtonEnabled("drawCard", enabled); }

    /**
     * Enables or disables the claim route button.
     *
     * @param enabled whether the button should be enabled
     */
    public void setClaimRouteEnabled(boolean enabled) { setButtonEnabled("claimRoute", enabled); }

    /**
     * Enables or disables the draw ticket button.
     *
     * @param enabled whether the button should be enabled
     */
    public void setDrawTicketEnabled(boolean enabled) { setButtonEnabled("drawTicket", enabled); }
}
