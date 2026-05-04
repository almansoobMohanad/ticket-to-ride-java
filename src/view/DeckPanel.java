package view;

import cards.TrainCard;
import controller.GameController;
import controller.GameListener;
import model.GameModel;
import view.handlers.DeckMouseHandler;
import view.renderers.TrainCardRenderer;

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

    private final TrainCardRenderer renderer = new TrainCardRenderer();
    private DeckMouseHandler mouseHandler;

    /**
     * Constructs the deck panel with the provided game model.
     *
     * @param model the game model used to access the train card deck
     */
    public DeckPanel(GameModel model) {
        this.model = model;
        setBackground(new Color(45, 25, 8));
        setPreferredSize(new Dimension(0, 150));
        setLayout(new BorderLayout());
        buildUI();
    }

    /**
     * Sets the controller that receives deck interaction events.
     *
     * @param controller the GameController to handle card draws
     */
    public void setController(GameController controller) {
        this.controller = controller;
        this.mouseHandler = new DeckMouseHandler(controller);
    }

    /**
     * Constructs the UI components including title, face-up slots, and deck button.
     */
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
                    mouseHandler.handleFaceUpCardClick(idx, interactive);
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
        deckButton.addActionListener(e -> mouseHandler.handleDrawFromDeckClick());
        row.add(deckButton);

        add(row, BorderLayout.CENTER);
        refreshCards();
    }

    /**
     * Creates an empty card slot with styling.
     *
     * @return a new empty panel for card display
     */
    private JPanel buildEmptySlot() {
        JPanel slot = new JPanel(new BorderLayout());
        slot.setPreferredSize(new Dimension(60, 90));
        slot.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return slot;
    }

    /**
     * Sets whether the deck is interactive and whether this is the second draw.
     *
     * @param interactive whether the face-up cards are clickable
     * @param secondDraw whether locomotives should be dimmed on second draws
     */
    public void setInteractive(boolean interactive, boolean secondDraw) {
        this.interactive = interactive;
        this.secondDraw  = secondDraw;
        deckButton.setEnabled(interactive);
        refreshCards();
    }

    /**
     * Refreshes the display of all face-up card slots based on current deck state.
     */
    public void refreshCards() {
        TrainCard[] faceUp = model.getFaceUpPile().getFaceUpCards();
        for (int i = 0; i < 5; i++) {
            TrainCard card = (i < faceUp.length) ? faceUp[i] : null;
            renderer.renderSlot(faceUpSlots[i], card, interactive, secondDraw);
        }
        revalidate();
        repaint();
    }

    /**
     * Invoked when the game starts, triggers card refresh.
     */
    @Override public void onGameStarted() { refreshCards(); }

    /**
     * Invoked when a move is made, triggers card refresh.
     */
    @Override public void onMoveMade()    { refreshCards(); }

    /**
     * Invoked when the turn changes, resets interactive state and refreshes cards.
     */
    @Override public void onTurnChanged() { setInteractive(false, false); refreshCards(); }

    /**
     * Invoked when the game ends.
     */
    @Override public void onGameOver()    {}
}