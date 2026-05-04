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

    public BoardPanel(GameModel model) {
        this.model = model;
        this.routeRenderer = new RouteRenderer(cityPositions);
        this.cityRenderer = new CityRenderer(cityPositions);
        this.mouseHandler = new MouseHandler(this);
        
        setBackground(new Color(34, 85, 34));
        buildCityPositions();
        setupMouseListeners();
    }

    public void setController(GameController controller) {
        this.controller = controller;
    }

    private void buildCityPositions() {
        for (City city : model.getCities()) {
            cityPositions.put(city.getName(), new Point(city.getXPosition(), city.getYPosition()));
        }
    }

    private void setupMouseListeners() {
        addMouseListener(mouseHandler);
        addMouseMotionListener(mouseHandler);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        routeRenderer.drawRoutes(g2d, model.getRoutes(), hoveredRoute);
        cityRenderer.drawCities(g2d);
    }

    // Delegate to mouse handler
    public void handleRouteClick(Route route) {
        if (controller != null && claimRouteMode) {
            claimRouteMode = false;
            SwingUtilities.invokeLater(() -> controller.onRouteClicked(route));
        }
    }

    public void handleRouteHover(Route route) {
        if (route != hoveredRoute) {
            hoveredRoute = route;
            repaint();
        }
    }

    public void applyClaimRouteMode() {
        claimRouteMode = true;
    }

    // Provide access for separate classes
    public GameModel getModel() {
        return model;
    }

    public Map<String, Point> getCityPositions() {
        return cityPositions;
    }

    // --- GameListener ---

    @Override public void onGameStarted()  { repaint(); }
    @Override public void onMoveMade()     { repaint(); }
    @Override public void onTurnChanged()  { repaint(); }
    @Override public void onGameOver()     { repaint(); }
}
