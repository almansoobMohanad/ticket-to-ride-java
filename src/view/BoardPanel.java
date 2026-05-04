package view;

import controller.GameController;
import controller.GameListener;
import map.City;
import map.Route;
import model.GameModel;
import view.handlers.MouseHandler;
import view.renderers.CityRenderer;
import view.renderers.RouteRenderer;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Renders the game map and handles user interactions.
 * Delegates drawing to specialized renderers.
 */
public class BoardPanel extends JPanel implements GameListener {

    private final GameModel model;
    private GameController controller;
    private final Map<String, Point> cityPositions = new HashMap<>();
    private final RouteRenderer routeRenderer;
    private final CityRenderer cityRenderer;
    private final MouseHandler mouseHandler;
    
    private Route hoveredRoute = null;
    private boolean claimRouteMode = false;

    /**
     * Constructs the board panel with the provided game model.
     *
     * @param model the game model containing map, cities, and routes
     */
    public BoardPanel(GameModel model) {
        this.model = model;
        this.routeRenderer = new RouteRenderer(cityPositions);
        this.cityRenderer = new CityRenderer(cityPositions);
        this.mouseHandler = new MouseHandler(this);
        
        setBackground(new Color(34, 85, 34));
        buildCityPositions();
        setupMouseListeners();
    }

    /**
     * Sets the controller that receives board interaction events.
     *
     * @param controller the GameController to handle board events
     */
    public void setController(GameController controller) {
        this.controller = controller;
    }

    /**
     * Initializes city position mappings from the game model.
     */
    private void buildCityPositions() {
        for (City city : model.getCities()) {
            cityPositions.put(city.getName(), new Point(city.getXPosition(), city.getYPosition()));
        }
    }

    /**
     * Registers mouse listeners for user interactions on the board.
     */
    private void setupMouseListeners() {
        addMouseListener(mouseHandler);
        addMouseMotionListener(mouseHandler);
    }

    /**
     * Renders the routes and cities on the board when the panel is painted.
     *
     * @param g the graphics context
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        routeRenderer.drawRoutes(g2d, model.getRoutes(), hoveredRoute);
        cityRenderer.drawCities(g2d);
    }

    /**
     * Handles a route click, delegating to controller if in claim-route mode.
     *
     * @param route the route that was clicked
     */
    public void handleRouteClick(Route route) {
        if (controller != null && claimRouteMode) {
            claimRouteMode = false;
            SwingUtilities.invokeLater(() -> controller.onRouteClicked(route));
        }
    }

    /**
     * Updates the hovered route and refreshes display if changed.
     *
     * @param route the route currently being hovered, or null
     */
    public void handleRouteHover(Route route) {
        if (route != hoveredRoute) {
            hoveredRoute = route;
            repaint();
        }
    }

    /**
     * Enters claim-route mode where the board awaits a route click.
     */
    public void applyClaimRouteMode() {
        claimRouteMode = true;
    }

    /**
     * Returns the underlying game model.
     *
     * @return the game model
     */
    public GameModel getModel() {
        return model;
    }

    /**
     * Returns the city position mapping.
     *
     * @return a map of city names to screen coordinates
     */
    public Map<String, Point> getCityPositions() {
        return cityPositions;
    }

    /**
     * Invoked when the game starts, triggers board refresh.
     */
    @Override public void onGameStarted()  { repaint(); }

    /**
     * Invoked when a move is made, triggers board refresh.
     */
    @Override public void onMoveMade()     { repaint(); }

    /**
     * Invoked when the turn changes, triggers board refresh.
     */
    @Override public void onTurnChanged()  { repaint(); }

    /**
     * Invoked when the game ends, triggers board refresh.
     */
    @Override public void onGameOver()     { repaint(); }
}
