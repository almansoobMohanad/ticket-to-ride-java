import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicketToRideGame extends JFrame {
    private JLabel statusLabel;
    private JButton claimRouteButton;
    private GameBoard gameBoard;
    private Player player;
    private Route targetRoute;

    public TicketToRideGame() {
        setTitle("Ticket to Ride - US Map Prototype");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeGame();
        initComponents();
    }

    private void initializeGame() {
        gameBoard = new GameBoard();
        player = new Player("Player 1");
        targetRoute = gameBoard.getRouteByIndex(0); // Los Angeles to San Francisco
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // Game board panel (center)
        JPanel boardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawGameBoard(g);
            }
        };
        boardPanel.setBackground(new Color(245, 222, 179));
        add(boardPanel, BorderLayout.CENTER);

        // Control panel (bottom)
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new BorderLayout());
        controlPanel.setBackground(new Color(139, 69, 19));
        controlPanel.setPreferredSize(new Dimension(800, 100));

        // Left side - Start button
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(139, 69, 19));
        claimRouteButton = new JButton("<html><center>START<br/>Claim Route</center></html>");
        claimRouteButton.setFont(new Font("Arial", Font.BOLD, 18));
        claimRouteButton.setBackground(new Color(34, 139, 34));
        claimRouteButton.setForeground(Color.BLACK);
        claimRouteButton.setFocusPainted(false);
        claimRouteButton.setPreferredSize(new Dimension(150, 60));
        claimRouteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                claimRoute();
            }
        });
        leftPanel.add(claimRouteButton);

        // Right side - Status and route info
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(new Color(139, 69, 19));

        // Train cars status
        statusLabel = new JLabel("Train cars: " + player.getTrainCars());
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        statusLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        // Route message
        JLabel routeLabel = new JLabel("Route: " + targetRoute.getRouteName() + " (" + targetRoute.getLength() + " cars)");
        routeLabel.setForeground(Color.YELLOW);
        routeLabel.setFont(new Font("Arial", Font.BOLD, 14));
        routeLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        rightPanel.add(Box.createVerticalStrut(20));
        rightPanel.add(statusLabel);
        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(routeLabel);

        controlPanel.add(leftPanel, BorderLayout.WEST);
        controlPanel.add(rightPanel, BorderLayout.EAST);

        add(controlPanel, BorderLayout.SOUTH);
    }

    private void drawGameBoard(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        gameBoard.draw(g2d);
    }

    private void claimRoute() {
        if (player.canClaimRoute(targetRoute)) {
            player.claimRoute(targetRoute);

            statusLabel.setText("Train cars: " + player.getTrainCars());
            claimRouteButton.setEnabled(false);
            claimRouteButton.setText("CLAIMED");
            claimRouteButton.setBackground(Color.GRAY);

            // Repaint to show claimed route in blue
            repaint();

            JOptionPane.showMessageDialog(this,
                    "You claimed the route from " + targetRoute.getRouteName() + "!\n" +
                            "Train cars used: " + targetRoute.getLength() + "\n" +
                            "Train cars remaining: " + player.getTrainCars(),
                    "Route Claimed!",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Cannot claim this route!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                TicketToRideGame game = new TicketToRideGame();
                game.setVisible(true);
            }
        });
    }
}
