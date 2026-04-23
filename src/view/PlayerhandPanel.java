package view;

import cards.CardType;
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

    public PlayerhandPanel(GameModel model) {
        this.model = model;
        setPreferredSize(new Dimension(300, 150));
        setBackground(new Color(60, 35, 10));
        setLayout(new BorderLayout());
        buildUI();
    }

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

    private void updateFromModel() {
        cardRow.removeAll();
        Player current = model.getCurrentPlayer();

        // Group cards by type
        Map<CardType, Integer> counts = new LinkedHashMap<>();
        for (TrainCard card : current.getTrainCards()) {
            counts.merge(card.getCardType(), 1, Integer::sum);
        }

        if (counts.isEmpty()) {
            JLabel empty = new JLabel("No cards in hand");
            empty.setForeground(Color.LIGHT_GRAY);
            empty.setFont(new Font("Arial", Font.ITALIC, 11));
            cardRow.add(empty);
        } else {
            for (Map.Entry<CardType, Integer> entry : counts.entrySet()) {
                cardRow.add(buildCardTile(entry.getKey(), entry.getValue()));
            }
        }

        cardRow.revalidate();
        cardRow.repaint();
    }

    private JPanel buildCardTile(CardType type, int count) {
        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(60, 90));
        card.setBackground(cardTypeToColor(type));
        card.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));

        JLabel name = new JLabel(type.name(), SwingConstants.CENTER);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Arial", Font.BOLD, 9));
        card.add(name, BorderLayout.CENTER);

        JLabel countLabel = new JLabel("x" + count, SwingConstants.CENTER);
        countLabel.setForeground(Color.WHITE);
        countLabel.setFont(new Font("Arial", Font.BOLD, 14));
        card.add(countLabel, BorderLayout.SOUTH);

        return card;
    }

    private Color cardTypeToColor(CardType type) {
        return switch (type) {
            case RED        -> new Color(200, 50,  50);
            case BLUE       -> new Color(50,  100, 200);
            case GREEN      -> new Color(50,  180, 50);
            case YELLOW     -> new Color(220, 200, 50);
            case BLACK      -> new Color(60,  60,  60);
            case WHITE      -> new Color(180, 180, 180);
            case ORANGE     -> new Color(230, 140, 50);
            case PINK       -> new Color(220, 130, 180);
            case LOCOMOTIVE -> new Color(180, 140, 20);
        };
    }

    // --- GameListener ---

    @Override public void onGameStarted()  { updateFromModel(); }
    @Override public void onMoveMade()     { updateFromModel(); }
    @Override public void onTurnChanged()  { updateFromModel(); }
    @Override public void onGameOver()     {}
}