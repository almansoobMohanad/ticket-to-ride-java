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

    /**
     * Constructs the main game window using the provided game engine.
     *
     * @param engine the game engine that provides the game model
     */
    public GameWindow(GameEngine engine) {
        setupWindow();
        setupPanels(engine);
    }

    /**
     * Sets the controller that receives UI interactions.
     * Propagates the controller to all child panels.
     *
     * @param controller the GameController to handle user events
     */
    public void setController(GameController controller) {
        this.controller = controller;
        boardPanel.setController(controller);
        actionPanel.setController(controller);
        deckPanel.setController(controller);
    }

    /**
     * Configures the main window frame properties.
     */
    private void setupWindow() {
        setTitle(WindowConfig.TITLE);
        setSize(WindowConfig.WIDTH, WindowConfig.HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new java.awt.BorderLayout());
    }

    /**
     * Creates and registers all child panels using the factory pattern.
     *
     * @param engine the game engine providing the model and event source
     */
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

    /**
     * Refreshes the window and all child panels to display current game state.
     */
    public void refresh() {
        revalidate();
        repaint();
    }

    /**
     * Displays a game-over dialog with the winner's name.
     *
     * @param winnerName the name of the winning player
     */
    public void showGameOver(String winnerName) {
        dialogService.showGameOver(this, winnerName);
    }

    /**
     * Enters claim-route mode where the board awaits a route click.
     */
    public void applyClaimRouteMode() {
        uiStateManager.enableClaimRouteMode();
    }

    /**
     * Enters card-drawing mode making the deck interactive and locking action buttons.
     */
    public void enableCardDrawing() {
        uiStateManager.enableCardDrawing();
    }

    /**
     * Marks this turn as the second draw, dimming face-up locomotives.
     */
    public void setSecondDraw() {
        uiStateManager.enableSecondCardDraw();
    }

    /**
     * Exits card-drawing mode, re-enabling action buttons and locking the deck.
     */
    public void resetTurnUI() {
        uiStateManager.resetToDefaultState();
    }

    /**
     * Shows a checkbox dialog for selecting which destination tickets to keep.
     *
     * @param drawn the destination cards just drawn
     * @param minKeep the minimum number of cards the player must keep
     * @return a list of cards the player chose to discard
     */
    public List<DestinationCard> showDestinationCardDialog(List<DestinationCard> drawn, int minKeep) {
        return dialogService.showDestinationCardDialog(this, drawn, minKeep);
    }

    /**
     * Replaces the current board panel with a new one.
     * Used when swapping between different board implementations.
     *
     * @param real the new board panel to use
     */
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