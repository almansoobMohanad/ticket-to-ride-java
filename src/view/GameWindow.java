package view;

import cards.DestinationCard;
import controller.GameController;
import engine.GameEngine;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Main application window for Ticket to Ride.
 * Acts as a shell that composes all UI panels together.
 * Contains no game logic or direct model access.
 */
public class GameWindow extends JFrame {

    private static final int WIDTH  = 1280;
    private static final int HEIGHT = 800;

    private GameController controller;

    // Panels
    private BoardPanel      boardPanel;
    private SidePanel       sidePanel;
    private PlayerhandPanel handPanel;
    private DeckPanel       deckPanel;
    private ActionPanel     actionPanel;

    private JPanel southArea;

    public GameWindow(GameEngine engine) {
        setupWindow();
        setupPanels(engine);
    }

    public void setController(GameController controller) {
        this.controller = controller;
        boardPanel.setController(controller);
        actionPanel.setController(controller);
        deckPanel.setController(controller);
    }

    private void setupWindow() {
        setTitle("Ticket to Ride");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());
    }

    private void setupPanels(GameEngine engine) {
        boardPanel  = new BoardPanel(engine.getModel());
        sidePanel   = new SidePanel(engine.getModel());
        handPanel   = new PlayerhandPanel(engine.getModel());
        deckPanel   = new DeckPanel(engine.getModel());
        actionPanel = new ActionPanel();

        // Bottom bar: hand | face-up deck | action buttons
        southArea = new JPanel(new BorderLayout());
        southArea.add(handPanel,   BorderLayout.WEST);
        southArea.add(deckPanel,   BorderLayout.CENTER);
        southArea.add(actionPanel, BorderLayout.EAST);

        add(boardPanel, BorderLayout.CENTER);
        add(sidePanel,  BorderLayout.EAST);
        add(southArea,  BorderLayout.SOUTH);

        engine.addListener(sidePanel);
        engine.addListener(handPanel);
        engine.addListener(boardPanel);
        engine.addListener(deckPanel);
    }

    // --- Called by GameController ---

    public void refresh() {
        revalidate();
        repaint();
    }

    public void showGameOver(String winnerName) {
        JOptionPane.showMessageDialog(
                this,
                winnerName + " wins!",
                "Game Over",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    /** Enters claim route mode: board waits for route click. */
    public void applyClaimRouteMode() {
        boardPanel.applyClaimRouteMode();
    }

    /** Enters card-drawing mode: deck becomes interactive, action buttons lock. */
    public void enableCardDrawing() {
        actionPanel.setAllEnabled(false);
        deckPanel.setInteractive(true, false);
    }

    /** Marks this as the second draw: face-up locomotives are dimmed. */
    public void setSecondDraw() {
        deckPanel.setInteractive(true, true);
    }

    /** Exits card-drawing mode: action buttons re-enabled, deck locked. */
    public void resetTurnUI() {
        actionPanel.setAllEnabled(true);
        deckPanel.setInteractive(false, false);
    }

    /**
     * Shows a checkbox dialog for the player to choose which destination tickets to keep.
     * @param drawn    cards just drawn
     * @param minKeep  minimum number the player must keep
     * @return list of cards the player chose to discard
     */
    public List<DestinationCard> showDestinationCardDialog(List<DestinationCard> drawn, int minKeep) {
        return DestinationCardDialog.show(this, drawn, minKeep);
    }

    // --- Swap method for real board panel when ready ---

    public void setBoardPanel(BoardPanel real) {
        remove(boardPanel);
        boardPanel = real;
        add(boardPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }
}