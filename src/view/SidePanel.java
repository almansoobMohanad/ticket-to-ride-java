package view;

import controller.GameListener;
import engine.LogEntry;
import model.GameModel;
import player.Player;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;

/**
 * Displays current player information and both player scores.
 * Implements GameListener to update itself when turns change.
 */
public class SidePanel extends JPanel implements GameListener {

    private static final int PANEL_WIDTH = 250;

    private final GameModel model;

    // Labels that get updated on refresh
    private static final Color LOG_SUCCESS  = new Color(0, 160, 0);
    private static final Color LOG_REJECTED = new Color(200, 0, 0);

    private JLabel currentPlayerLabel;
    private JLabel playerOneScoreLabel;
    private JLabel playerTwoScoreLabel;
    private JLabel playerOneTrainsLabel;
    private JLabel playerTwoTrainsLabel;
    private JLabel playerOneTimeLabel;
    private JLabel playerTwoTimeLabel;
    private JLabel turnPhaseLabel;
    private JTextPane logPane;

    /**
     * Constructs the side panel with the provided game model.
     *
     * @param model the game model used to display scores and status
     */
    public SidePanel(GameModel model) {
        this.model = model;
        setPreferredSize(new Dimension(PANEL_WIDTH, 0));
        setBackground(new Color(40, 40, 40));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        buildUI();
    }

    /**
     * Builds the UI sections including game title, current turn, scores, and train counts.
     */
    private void buildUI() {
        add(Box.createVerticalStrut(20));
        add(buildSectionTitle("TICKET TO RIDE"));
        add(Box.createVerticalStrut(20));
        add(buildDivider());
        add(Box.createVerticalStrut(15));

        add(buildSectionTitle("CURRENT TURN"));
        add(Box.createVerticalStrut(8));
        currentPlayerLabel = buildInfoLabel("Player 1");
        turnPhaseLabel     = buildInfoLabel("Choose an action");
        add(currentPlayerLabel);
        add(Box.createVerticalStrut(4));
        add(turnPhaseLabel);

        add(Box.createVerticalStrut(15));
        add(buildDivider());
        add(Box.createVerticalStrut(15));

        add(buildSectionTitle("SCORES"));
        add(Box.createVerticalStrut(8));
        playerOneScoreLabel  = buildInfoLabel("Player 1:  0 pts");
        playerTwoScoreLabel  = buildInfoLabel("Player 2:  0 pts");
        add(playerOneScoreLabel);
        add(Box.createVerticalStrut(4));
        add(playerTwoScoreLabel);

        add(Box.createVerticalStrut(15));
        add(buildDivider());
        add(Box.createVerticalStrut(15));

        add(buildSectionTitle("TRAINS REMAINING"));
        add(Box.createVerticalStrut(8));
        playerOneTrainsLabel = buildInfoLabel("Player 1:  45");
        playerTwoTrainsLabel = buildInfoLabel("Player 2:  45");
        add(playerOneTrainsLabel);
        add(Box.createVerticalStrut(4));
        add(playerTwoTrainsLabel);

        add(Box.createVerticalStrut(15));
        add(buildDivider());
        add(Box.createVerticalStrut(15));

        add(buildSectionTitle("TIME REMAINING"));
        add(Box.createVerticalStrut(8));
        playerOneTimeLabel = buildInfoLabel("Player 1:  15:00");
        playerTwoTimeLabel = buildInfoLabel("Player 2:  15:00");
        add(playerOneTimeLabel);
        add(Box.createVerticalStrut(4));
        add(playerTwoTimeLabel);

        add(Box.createVerticalStrut(15));
        add(buildDivider());
        add(Box.createVerticalStrut(8));
        add(buildSectionTitle("ACTION LOG"));
        add(Box.createVerticalStrut(8));

        logPane = new JTextPane();
        logPane.setEditable(false);
        logPane.setBackground(new Color(25, 25, 25));
        JScrollPane logScroll = new JScrollPane(logPane);
        logScroll.setBorder(BorderFactory.createEmptyBorder(2, 8, 8, 8));
        logScroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        logScroll.setAlignmentX(Component.CENTER_ALIGNMENT);
        logScroll.setMaximumSize(new Dimension(PANEL_WIDTH, Integer.MAX_VALUE));
        logScroll.setPreferredSize(new Dimension(PANEL_WIDTH - 16, 150));
        add(logScroll);
    }

    /**
     * Creates a styled section title label.
     *
     * @param text the title text
     * @return a styled JLabel
     */
    private JLabel buildSectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    /**
     * Creates a styled information label.
     *
     * @param text the label text
     * @return a styled JLabel
     */
    private JLabel buildInfoLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.LIGHT_GRAY);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    /**
     * Creates a styled divider separator.
     *
     * @return a styled JSeparator
     */
    private JSeparator buildDivider() {
        JSeparator sep = new JSeparator();
        sep.setForeground(Color.GRAY);
        sep.setMaximumSize(new Dimension(PANEL_WIDTH - 40, 1));
        return sep;
    }

    /**
     * Updates all display labels based on current game state from the model.
     */
    private void updateLabels() {
        Player p1 = model.getPlayers().get(0);
        Player p2 = model.getPlayers().get(1);

        currentPlayerLabel.setText(model.getCurrentPlayerName());
        playerOneScoreLabel.setText("Player 1:  " + p1.getScore() + " pts");
        playerTwoScoreLabel.setText("Player 2:  " + p2.getScore() + " pts");
        playerOneTrainsLabel.setText("Player 1:  " + p1.getTrainCarPieces());
        playerTwoTrainsLabel.setText("Player 2:  " + p2.getTrainCarPieces());
        playerOneTimeLabel.setText("Player 1:  " + formatTime(p1.getRemainingTimeMs()));
        playerTwoTimeLabel.setText("Player 2:  " + formatTime(p2.getRemainingTimeMs()));

        repaint();
    }

    private String formatTime(long ms) {
        long totalSeconds = ms / 1000;
        return String.format("%02d:%02d", totalSeconds / 60, totalSeconds % 60);
    }

    /**
     * Invoked when the game starts, updates the display.
     */
    @Override public void onGameStarted() { updateLabels(); }

    /**
     * Invoked when a move is made, updates the display.
     */
    @Override public void onMoveMade()    { updateLabels(); }

    /**
     * Invoked when the turn changes, updates the display.
     */
    @Override public void onTurnChanged() { updateLabels(); }

    /**
     * Invoked once per second by the turn timer; refreshes the time display.
     */
    @Override public void onTimerTick()   { updateLabels(); }

    /**
     * Invoked when the game ends, updates the display and shows "Game Over!".
     */
    @Override public void onGameOver()    {
        updateLabels();
        currentPlayerLabel.setText("Game Over!");
        repaint();
    }

    /**
     * Appends a log entry to the action log at the bottom of the panel.
     */
    @Override
    public void onActionLogged(LogEntry entry) {
        Color colour = entry.getType() == LogEntry.Type.SUCCESS ? LOG_SUCCESS : LOG_REJECTED;
        StyledDocument doc = logPane.getStyledDocument();
        Style style = logPane.addStyle(null, null);
        StyleConstants.setForeground(style, colour);
        StyleConstants.setFontSize(style, 11);
        try {
            doc.insertString(doc.getLength(), entry.getMessage() + "\n", style);
        } catch (BadLocationException ignored) {}
        logPane.setCaretPosition(doc.getLength());
    }
}
