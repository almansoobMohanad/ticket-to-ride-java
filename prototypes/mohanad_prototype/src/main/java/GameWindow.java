import javax.swing.*;
import java.awt.*;

/**
 * GUI for Dice Roller Game
 * Handles all Swing components and user interface
 */
public class GameWindow extends JFrame {
    private DiceGame game;
    private JLabel resultLabel;
    private JLabel scoreLabel;

    public GameWindow(DiceGame game) {
        this.game = game;
        setupWindow();
    }

    private void setupWindow() {
        setTitle("Simple Dice Roller Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(200, 220, 255));

        // Title
        JLabel titleLabel = new JLabel("Dice Roller Game");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Instructions
        JLabel instructionLabel = new JLabel("Roll the dice and get a number between 1-6!");
        instructionLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        instructionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Result display
        resultLabel = new JLabel("Press 'Roll' to start");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));
        resultLabel.setForeground(new Color(0, 100, 0));
        resultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Score display
        scoreLabel = new JLabel("Total Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Roll button
        JButton rollButton = new JButton("Roll Dice");
        rollButton.setFont(new Font("Arial", Font.PLAIN, 14));
        rollButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        rollButton.addActionListener(e -> handleRoll());

        // Reset button
        JButton resetButton = new JButton("Reset Score");
        resetButton.setFont(new Font("Arial", Font.PLAIN, 12));
        resetButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        resetButton.addActionListener(e -> handleReset());

        // Add components to panel
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(instructionLabel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(resultLabel);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(scoreLabel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(rollButton);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(resetButton);

        setContentPane(mainPanel);
    }

    private void handleRoll() {
        int roll = game.rollDice();
        game.addScore(roll);

        resultLabel.setText("You rolled: " + roll);
        scoreLabel.setText("Total Score: " + game.getScore());

        // Color coding
        if (roll >= 5) {
            resultLabel.setForeground(new Color(0, 150, 0));
        } else if (roll >= 3) {
            resultLabel.setForeground(new Color(100, 100, 0));
        } else {
            resultLabel.setForeground(new Color(150, 0, 0));
        }
    }

    private void handleReset() {
        game.resetScore();
        scoreLabel.setText("Total Score: 0");
        resultLabel.setText("Press 'Roll' to start");
        resultLabel.setForeground(new Color(0, 100, 0));
    }

    public void display() {
        setVisible(true);
    }
}
