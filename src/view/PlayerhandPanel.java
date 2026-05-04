package view;

import cards.CardType;
import cards.DestinationCard;
import cards.TrainCard;
import controller.GameListener;
import model.GameModel;
import player.Player;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Displays the current player's train card hand, grouped by card type with a count badge.
 * Implements GameListener to refresh when turns change or moves are made.
 */
public class PlayerhandPanel extends JPanel implements GameListener {

    private final GameModel model;
    private JPanel cardRow;

    /**
     * Constructs the player hand panel with the provided game model.
     *
     * @param model the game model used to access player hands
     */
    public PlayerhandPanel(GameModel model) {
        this.model = model;
        setPreferredSize(new Dimension(600, 150));
        setBackground(new Color(60, 35, 10));
        setLayout(new BorderLayout());
        buildUI();
    }

    /**
     * Builds the UI including title and scrollable card row.
     */
    private void buildUI() {
        JLabel title = new JLabel("  Your Hand");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 13));
        add(title, BorderLayout.NORTH);

        cardRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        cardRow.setBackground(new Color(60, 35, 10));

        JScrollPane scroll = new JScrollPane(cardRow,
                JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(new Color(60, 35, 10));
        add(scroll, BorderLayout.CENTER);

        updateFromModel();
    }

    /**
     * Refreshes the hand display based on the current player's cards from the model.
     */
    private void updateFromModel() {
        cardRow.removeAll();
        Player current = model.getCurrentPlayer();

        // --- Train cards ---
        Map<CardType, Integer> counts = new LinkedHashMap<>();
        for (TrainCard card : current.getTrainCards()) {
            counts.merge(card.getType(), 1, Integer::sum);
        }

        if (counts.isEmpty()) {
            JLabel empty = new JLabel("No train cards");
            empty.setForeground(Color.LIGHT_GRAY);
            empty.setFont(new Font("Arial", Font.ITALIC, 11));
            cardRow.add(empty);
        } else {
            for (Map.Entry<CardType, Integer> entry : counts.entrySet()) {
                cardRow.add(buildTrainCardTile(entry.getKey(), entry.getValue()));
            }
        }

        // --- Divider ---
        JSeparator divider = new JSeparator(JSeparator.VERTICAL);
        divider.setPreferredSize(new Dimension(2, 90));
        divider.setForeground(Color.GRAY);
        cardRow.add(divider);

        // --- Destination tickets ---
        if (current.getDestCards().isEmpty()) {
            JLabel empty = new JLabel("No tickets");
            empty.setForeground(Color.LIGHT_GRAY);
            empty.setFont(new Font("Arial", Font.ITALIC, 11));
            cardRow.add(empty);
        } else {
            for (DestinationCard card : current.getDestCards()) {
                cardRow.add(buildDestCardTile(card));
            }
        }

        cardRow.revalidate();
        cardRow.repaint();
    }

    /**
     * Builds a tile for displaying a train card type with its count.
     *
     * @param type the card type to display
     * @param count the number of cards of this type
     * @return a styled JPanel representing the card tile
     */
    private JPanel buildTrainCardTile(CardType type, int count) {
        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(60, 90));
        card.setBackground(type.getColor().toAwtColor());
        card.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));

        JLabel name = new JLabel(type.getName(), SwingConstants.CENTER);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Arial", Font.BOLD, 9));
        card.add(name, BorderLayout.CENTER);

        JLabel countLabel = new JLabel("x" + count, SwingConstants.CENTER);
        countLabel.setForeground(Color.WHITE);
        countLabel.setFont(new Font("Arial", Font.BOLD, 14));
        card.add(countLabel, BorderLayout.SOUTH);

        return card;
    }

    /**
     * Builds a tile for displaying a destination card.
     *
     * @param card the destination card to display
     * @return a styled JPanel representing the destination card tile
     */
    private JPanel buildDestCardTile(DestinationCard card) {

        if (card == null) {
            JPanel destCard = new JPanel(new BorderLayout());
            destCard.setPreferredSize(new Dimension(100, 90));
            JLabel error = new JLabel("Invalid Card", SwingConstants.CENTER);
            error.setForeground(Color.RED);
            destCard.add(error, BorderLayout.CENTER);
            return destCard;
        }

        JPanel destCard = new JPanel(new BorderLayout());
        destCard.setPreferredSize(new Dimension(100, 90));
        destCard.setBackground(new Color(30, 80, 55));
        destCard.setBorder(BorderFactory.createLineBorder(new Color(80, 160, 100), 1));

        JLabel cities = new JLabel(
                "<html><center>" + card.getCity1().getName()
                + " → " + card.getCity2().getName() + "</center></html>",
                SwingConstants.CENTER);
        cities.setForeground(Color.WHITE);
        cities.setFont(new Font("Arial", Font.PLAIN, 8));
        destCard.add(cities, BorderLayout.CENTER);

        JLabel points = new JLabel(card.getPoints() + " pts", SwingConstants.CENTER);
        points.setForeground(new Color(255, 220, 50));
        points.setFont(new Font("Arial", Font.BOLD, 10));
        destCard.add(points, BorderLayout.SOUTH);

        return destCard;
    }

    /**
     * Invoked when the game starts, updates the hand display.
     */
    @Override public void onGameStarted()  { updateFromModel(); }

    /**
     * Invoked when a move is made, updates the hand display.
     */
    @Override public void onMoveMade()     { updateFromModel(); }

    /**
     * Invoked when the turn changes, updates the hand display for the current player.
     */
    @Override public void onTurnChanged()  { updateFromModel(); }

    /**
     * Invoked when the game ends.
     */
    @Override public void onGameOver()     {}
}