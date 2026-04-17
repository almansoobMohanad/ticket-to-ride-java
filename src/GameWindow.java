import javax.swing.*;
import java.awt.*;

/**
 * Main application window for Ticket to Ride.
 * Composes and displays all UI panels and forwards
 * user interactions to GameController. Contains no game logic.
 */
public class GameWindow extends JFrame {

    private static final int WIDTH  = 1280;
    private static final int HEIGHT = 800;

    private GameController controller;

    // Panels — placeholders until teammates deliver real ones
    private JPanel boardArea;
    private JPanel sidePanel;
    private JPanel bottomPanel;

    // Info labels updated on refresh
    private JLabel currentPlayerLabel;
    private JLabel currentScoreLabel;

    public GameWindow() {
        setupWindow();
        setupPanels();
    }

    // Called by Application after controller is built
    public void setController(GameController controller) {
        this.controller = controller;
    }

    private void setupWindow() {
        setTitle("Ticket to Ride");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());
    }

    private void setupPanels() {
        boardArea = buildBoardPlaceholder();
        sidePanel = buildSidePanelPlaceholder();
        bottomPanel = buildBottomPanelPlaceholder();

        add(boardArea,   BorderLayout.CENTER);
        add(sidePanel,   BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    // --- Placeholder builders ---
    // Each of these will be replaced by a real panel from teammates

    private JPanel buildBoardPlaceholder() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(34, 85, 34)); // green like a game board
        JLabel label = new JLabel("Board goes here", SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildSidePanelPlaceholder() {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(250, HEIGHT));
        panel.setBackground(new Color(50, 50, 50));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Player Info");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        currentPlayerLabel = new JLabel("Current: Player 1");
        currentPlayerLabel.setForeground(Color.LIGHT_GRAY);
        currentPlayerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        currentScoreLabel = new JLabel("Score: 0");
        currentScoreLabel.setForeground(Color.LIGHT_GRAY);
        currentScoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalStrut(20));
        panel.add(title);
        panel.add(Box.createVerticalStrut(10));
        panel.add(currentPlayerLabel);
        panel.add(Box.createVerticalStrut(5));
        panel.add(currentScoreLabel);

        return panel;
    }

    private JPanel buildBottomPanelPlaceholder() {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(WIDTH, 150));
        panel.setBackground(new Color(70, 40, 10)); // brown like card table
        JLabel label = new JLabel("Player hand goes here");
        label.setForeground(Color.WHITE);
        panel.add(label);
        return panel;
    }

    // --- Called by GameController ---

    public void refresh() {
        // Teammates will pass real model data here later
        // For now just repaints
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

    // --- Swap methods for when teammates deliver real panels ---
    // Call these from Application.java when ready

    public void setBoardPanel(JPanel realBoardPanel) {
        remove(boardArea);
        boardArea = realBoardPanel;
        add(boardArea, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    public void setSidePanel(JPanel realSidePanel) {
        remove(sidePanel);
        sidePanel = realSidePanel;
        add(sidePanel, BorderLayout.EAST);
        revalidate();
        repaint();
    }

    public void setBottomPanel(JPanel realBottomPanel) {
        remove(bottomPanel);
        bottomPanel = realBottomPanel;
        add(bottomPanel, BorderLayout.SOUTH);
        revalidate();
        repaint();
    }
}