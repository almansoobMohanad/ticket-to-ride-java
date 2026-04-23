package view;

import cards.CardType;
import cards.TrainCard;
import controller.GameController;
import controller.GameListener;
import model.GameModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Displays the 5 face-up train cards and a face-down deck draw button.
 * Becomes interactive only when the player has clicked "Draw Card".
 */
public class DeckPanel extends JPanel implements GameListener {

    private final GameModel model;
    private GameController controller;

    private boolean interactive = false;
    private boolean secondDraw  = false;

    private final JPanel[] faceUpSlots = new JPanel[5];
    private JButton deckButton;

    public DeckPanel(GameModel model) {
        this.model = model;
        setBackground(new Color(45, 25, 8));
        setPreferredSize(new Dimension(0, 150));
        setLayout(new BorderLayout());
        buildUI();
    }

    public void setController(GameController controller) {
        this.controller = controller;
    }

    // --- UI construction ---

    private void buildUI() {
        JLabel title = new JLabel("  Train Card Deck");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 13));
        add(title, BorderLayout.NORTH);

        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        row.setBackground(new Color(45, 25, 8));

        for (int i = 0; i < 5; i++) {
            faceUpSlots[i] = buildEmptySlot();
            row.add(faceUpSlots[i]);
            final int idx = i;
            faceUpSlots[i].addMouseListener(new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) {
                    if (interactive && controller != null)
                        controller.onFaceUpCardClicked(idx);
                }
            });
        }

        deckButton = new JButton("<html><center>Draw<br>Deck</center></html>");
        deckButton.setPreferredSize(new Dimension(60, 90));
        deckButton.setBackground(new Color(30, 60, 120));
        deckButton.setForeground(Color.WHITE);
        deckButton.setFont(new Font("Arial", Font.BOLD, 10));
        deckButton.setFocusPainted(false);
        deckButton.setBorderPainted(false);
        deckButton.setEnabled(false);
        deckButton.addActionListener(e -> {
            if (controller != null) controller.onDrawFromDeckClicked();
        });
        row.add(deckButton);

        add(row, BorderLayout.CENTER);
        refreshCards();
    }

    private JPanel buildEmptySlot() {
        JPanel slot = new JPanel(new BorderLayout());
        slot.setPreferredSize(new Dimension(60, 90));
        slot.setBackground(Color.DARK_GRAY);
        slot.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        slot.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return slot;
    }

    // --- State control (called by GameController) ---

    public void setInteractive(boolean interactive, boolean secondDraw) {
        this.interactive = interactive;
        this.secondDraw  = secondDraw;
        deckButton.setEnabled(interactive);
        refreshCards();
    }

    // --- Rendering ---

    public void refreshCards() {
        TrainCard[] faceUp = model.getFaceUpPile().getFaceUpCards();
        for (int i = 0; i < 5; i++) {
            TrainCard card = (i < faceUp.length) ? faceUp[i] : null;
            renderSlot(faceUpSlots[i], card);
        }
        revalidate();
        repaint();
    }

    private void renderSlot(JPanel slot, TrainCard card) {
        slot.removeAll();
        if (card == null) {
            slot.setBackground(Color.DARK_GRAY);
            slot.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
            JLabel lbl = new JLabel("Empty", SwingConstants.CENTER);
            lbl.setForeground(Color.GRAY);
            lbl.setFont(new Font("Arial", Font.PLAIN, 9));
            slot.add(lbl, BorderLayout.CENTER);
        } else {
            boolean isLoco    = card.getType() == CardType.LOCOMOTIVE;
            boolean dimmed    = secondDraw && isLoco;
            Color   baseColor = cardTypeToColor(card.getType());

            slot.setBackground(dimmed ? Color.DARK_GRAY : baseColor);
            slot.setBorder(interactive && !dimmed
                    ? BorderFactory.createLineBorder(Color.YELLOW, 2)
                    : BorderFactory.createLineBorder(Color.WHITE, 1));

            JLabel lbl = new JLabel(card.getType().name(), SwingConstants.CENTER);
            lbl.setForeground(dimmed ? Color.GRAY : Color.WHITE);
            lbl.setFont(new Font("Arial", Font.BOLD, 9));
            slot.add(lbl, BorderLayout.CENTER);
        }
        slot.revalidate();
        slot.repaint();
    }

    private Color cardTypeToColor(CardType type) {
        return switch (type) {
            case RED        -> new Color(200, 50,  50);
            case BLUE       -> new Color(50,  100, 200);
            case GREEN      -> new Color(50,  180, 50);
            case YELLOW     -> new Color(220, 200, 50);
            case BLACK      -> new Color(60,  60,  60);
            case WHITE      -> new Color(200, 200, 200);
            case ORANGE     -> new Color(230, 140, 50);
            case PINK       -> new Color(220, 130, 180);
            case LOCOMOTIVE -> new Color(180, 140, 20);
        };
    }

    // --- GameListener ---

    @Override public void onGameStarted() { refreshCards(); }
    @Override public void onMoveMade()    { refreshCards(); }
    @Override public void onTurnChanged() { setInteractive(false, false); refreshCards(); }
    @Override public void onGameOver()    {}
}