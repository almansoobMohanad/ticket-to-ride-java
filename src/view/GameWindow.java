package view;

import cards.DestinationCard;
import controller.GameController;
import engine.GameEngine;
import view.dialogs.DialogService;
import view.factory.PanelFactory;
import view.state.UIStateManager;

import javax.swing.*;
import java.util.List;

/**
 * Main application window for Ticket to Ride.
 * Acts as a shell that composes all UI panels together.
 * Contains no game logic or direct model access.
 */
public class GameWindow extends JFrame {


    private GameController controller;

    // Panels
    private PanelFactory.PanelBundle panelBundle;
    private BoardPanel      boardPanel;
    private SidePanel       sidePanel;
    private PlayerhandPanel handPanel;
    private DeckPanel       deckPanel;
    private ActionPanel     actionPanel;

    private JPanel southArea;

    // Services
    private UIStateManager uiStateManager;
    private DialogService dialogService;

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
        setTitle(WindowConfig.TITLE);
        setSize(WindowConfig.WIDTH, WindowConfig.HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new java.awt.BorderLayout());
    }

    private void setupPanels(GameEngine engine) {
        // Create panels using factory
        panelBundle = PanelFactory.createPanels(engine.getModel());
        boardPanel = panelBundle.boardPanel;
        sidePanel = panelBundle.sidePanel;
        handPanel = panelBundle.handPanel;
        deckPanel = panelBundle.deckPanel;
        actionPanel = panelBundle.actionPanel;

        // Initialize services
        uiStateManager = new UIStateManager(boardPanel, deckPanel, actionPanel);
        dialogService = new DialogService();

        // Register listeners
        PanelFactory.registerListeners(engine, panelBundle);

        // Setup layout
        southArea = new JPanel(new java.awt.BorderLayout());
        southArea.add(handPanel,   java.awt.BorderLayout.WEST);
        southArea.add(deckPanel,   java.awt.BorderLayout.CENTER);
        southArea.add(actionPanel, java.awt.BorderLayout.EAST);

        add(boardPanel, java.awt.BorderLayout.CENTER);
        add(sidePanel,  java.awt.BorderLayout.EAST);
        add(southArea,  java.awt.BorderLayout.SOUTH);
    }

    // --- Called by GameController ---

    public void refresh() {
        revalidate();
        repaint();
    }

    public void showGameOver(String winnerName) {
        dialogService.showGameOver(this, winnerName);
    }

    /** Enters claim route mode: board waits for route click. */
    public void applyClaimRouteMode() {
        uiStateManager.enableClaimRouteMode();
    }

    /** Enters card-drawing mode: deck becomes interactive, action buttons lock. */
    public void enableCardDrawing() {
        uiStateManager.enableCardDrawing();
    }

    /** Marks this as the second draw: face-up locomotives are dimmed. */
    public void setSecondDraw() {
        uiStateManager.enableSecondCardDraw();
    }

    /** Exits card-drawing mode: action buttons re-enabled, deck locked. */
    public void resetTurnUI() {
        uiStateManager.resetToDefaultState();
    }

    /**
     * Shows a checkbox dialog for the player to choose which destination tickets to keep.
     * @param drawn    cards just drawn
     * @param minKeep  minimum number the player must keep
     * @return list of cards the player chose to discard
     */
    public List<DestinationCard> showDestinationCardDialog(List<DestinationCard> drawn, int minKeep) {
        return dialogService.showDestinationCardDialog(this, drawn, minKeep);
    }

    // --- Swap method for real board panel when ready ---

    public void setBoardPanel(BoardPanel real) {
        remove(boardPanel);
        boardPanel = real;
        panelBundle.boardPanel = real;
        uiStateManager.setBoardPanel(real);
        add(boardPanel, java.awt.BorderLayout.CENTER);
        revalidate();
        repaint();
    }
}