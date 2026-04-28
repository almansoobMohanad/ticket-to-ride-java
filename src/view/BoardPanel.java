package view;
import controller.GameController;
import controller.GameListener;
import map.City;
import map.CityRepository;
import map.Route;
import map.RouteColour;
import model.GameModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

/**
 * Renders the game map showing cities and routes.
 * Handles mouse clicks on routes and forwards them to GameController.
 * Implements GameListener to repaint when game state changes.
 */
public class BoardPanel extends JPanel implements GameListener {

    private final GameModel model;
    private GameController controller;

    // Fixed pixel positions for each city on the board
    private final Map<String, Point> cityPositions = new HashMap<>();

    // Currently highlighted route (hovered)
    private Route hoveredRoute = null;

    private boolean claimRouteMode = false;

    public BoardPanel(GameModel model) {
        this.model = model;
        setBackground(new Color(34, 85, 34));
        buildCityPositions();
        setupMouseListeners();
    }

    public void setController(GameController controller) {
        this.controller = controller;
    }

    // --- City positions on screen ---
    // For now just two cities for testing
    // Teammates expand this when they add the full map

    private void buildCityPositions() {
        CityRepository cityRepo = CityRepository.getInstance();
        Map<String, City> allCities = cityRepo.getAllCities();
        ArrayList<City> cities = model.getGameMap().getCities();

        for (City city : allCities.values()) {
            cityPositions.put(city.getName(), new Point(city.getXPosition(), city.getYPosition()));
        }

        cityPositions.put("London", new Point(300, 300));
        cityPositions.put("Paris",  new Point(700, 300));
        // teammates add more cities here
    }

    // --- Mouse handling ---

    private void setupMouseListeners() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleClick(e.getX(), e.getY());
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                handleHover(e.getX(), e.getY());
            }
        });
    }

    private void handleClick(int x, int y) {
        if (controller == null) return;
        if (!claimRouteMode) return;
        for (Route route : model.getGameMap().getRoutes()) {
            if (isNearRoute(x, y, route)) {
                if (route.isClaimed()) {
                    JOptionPane.showMessageDialog(null, "This route is already claimed.", "Invalid Move", JOptionPane.WARNING_MESSAGE);
                    claimRouteMode = false;
                    return;
                }
                claimRouteMode = false;
                // only called onRouteClicked after mouse event fully finishes inside loop
                SwingUtilities.invokeLater(() -> controller.onRouteClicked(route));
                return;
            }
        }
    }

    private void handleHover(int x, int y) {
        Route found = null;
        for (Route route : model.getGameMap().getRoutes()) {
            if (isNearRoute(x, y, route)) {
                found = route;
                break;
            }
        }
        if (found != hoveredRoute) {
            hoveredRoute = found;
            repaint();
        }
    }

    // Checks if a click point is within 10px of a route line
    private boolean isNearRoute(int x, int y, Route route) {
        Point a = cityPositions.get(route.getCityA().getName());
        Point b = cityPositions.get(route.getCityB().getName());
        if (a == null || b == null) return false;

        // Distance from point to line segment
        double dist = pointToLineDistance(x, y, a.x, a.y, b.x, b.y);
        return dist < 10;
    }

    private double pointToLineDistance(int px, int py,
                                       int x1, int y1,
                                       int x2, int y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double lenSq = dx * dx + dy * dy;
        double t = ((px - x1) * dx + (py - y1) * dy) / lenSq;
        t = Math.max(0, Math.min(1, t));
        double nearX = x1 + t * dx;
        double nearY = y1 + t * dy;
        double distX = px - nearX;
        double distY = py - nearY;
        return Math.sqrt(distX * distX + distY * distY);
    }

    // --- Painting ---

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        drawRoutes(g2d);
        drawCities(g2d);
    }

    private void drawRoutes(Graphics2D g2d) {
        for (Route route : model.getGameMap().getRoutes()) {
            drawSingleRoute(g2d, route);
        }
    }

    private void drawSingleRoute(Graphics2D g2d, Route route) {
        Point a = cityPositions.get(route.getCityA().getName());
        Point b = cityPositions.get(route.getCityB().getName());
        if (a == null || b == null) return;

        // Claimed routes show owner colour, unclaimed show route colour
        Color routeColor = route.isClaimed()
                ? playerColourToAwtColor(route.getPlayerClaim().getPlayerColour())
                : toAwtColor(route.getColour());

        // Highlight hovered route
        if (route == hoveredRoute && !route.isClaimed()) {
            routeColor = routeColor.brighter();
        }

        if (route.isClaimed()) {
            drawClaimedRoute(g2d, a.x, a.y, b.x, b.y, routeColor);
        } else {
            g2d.setColor(routeColor);
            g2d.setStroke(new BasicStroke(12, BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND));
            g2d.drawLine(a.x, a.y, b.x, b.y);
            drawSegments(g2d, a, b, route.getDistance(), routeColor);
        }
    }

    private void drawClaimedRoute(Graphics2D g2d, int x1, int y1, int x2, int y2, Color color) {
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(color);

        double dx = x2 - x1;
        double dy = y2 - y1;
        double length = Math.sqrt(dx * dx + dy * dy);

        double ux = -dy / length;
        double uy = dx / length;

        int railWidth = 6;
        int rungSpacing = 10;

        g2d.setStroke(new BasicStroke(2));
        g2d.drawLine((int)(x1 + ux * railWidth), (int)(y1 + uy * railWidth),
                     (int)(x2 + ux * railWidth), (int)(y2 + uy * railWidth));
        g2d.drawLine((int)(x1 - ux * railWidth), (int)(y1 - uy * railWidth),
                     (int)(x2 - ux * railWidth), (int)(y2 - uy * railWidth));

        for (double i = 0; i <= length; i += rungSpacing) {
            double t = i / length;
            int currX = (int)(x1 + t * dx);
            int currY = (int)(y1 + t * dy);

            g2d.drawLine((int)(currX + ux * railWidth), (int)(currY + uy * railWidth),
                         (int)(currX - ux * railWidth), (int)(currY - uy * railWidth));
        }
    }

    private void drawSegments(Graphics2D g2d, Point a, Point b,
                              int count, Color color) {
        for (int i = 0; i < count; i++) {
            double t1 = (double) i / count;
            double t2 = (double)(i + 1) / count;

            int x1 = (int)(a.x + t1 * (b.x - a.x));
            int y1 = (int)(a.y + t1 * (b.y - a.y));
            int x2 = (int)(a.x + t2 * (b.x - a.x));
            int y2 = (int)(a.y + t2 * (b.y - a.y));

            // Draw a small circle at each segment midpoint
            int mx = (x1 + x2) / 2;
            int my = (y1 + y2) / 2;

            g2d.setColor(color.darker());
            g2d.fillOval(mx - 8, my - 8, 16, 16);
            g2d.setColor(color);
            g2d.fillOval(mx - 6, my - 6, 12, 12);
        }
    }

    private void drawCities(Graphics2D g2d) {
        for (Map.Entry<String, Point> entry : cityPositions.entrySet()) {
            String name = entry.getKey();
            Point  pos  = entry.getValue();

            // City dot
            g2d.setColor(Color.WHITE);
            g2d.fillOval(pos.x - 10, pos.y - 10, 20, 20);
            g2d.setColor(Color.BLACK);
            g2d.setStroke(new BasicStroke(2));
            g2d.drawOval(pos.x - 10, pos.y - 10, 20, 20);

            // City name
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 13));
            g2d.drawString(name, pos.x - 15, pos.y - 15);
        }
    }

    private Color playerColourToAwtColor(player.Colour colour) {
        return switch (colour) {
            case RED    -> new Color(200, 50, 50);
            case BLUE   -> new Color(50, 100, 200);
            case GREEN  -> new Color(50, 180, 50);
            case BLACK  -> new Color(40, 40, 40);
            case YELLOW -> new Color(220, 200, 50);
        };
    }

    // Converts RouteColour enum to java.awt.Color
    private Color toAwtColor(RouteColour colour) {
        return switch (colour) {
            case RED    -> new Color(200, 50, 50);
            case BLUE   -> new Color(50, 100, 200);
            case GREEN  -> new Color(50, 180, 50);
            case YELLOW -> new Color(220, 200, 50);
            case BLACK  -> new Color(40, 40, 40);
            case WHITE  -> new Color(230, 230, 230);
            case ORANGE -> new Color(230, 140, 50);
            case PINK   -> new Color(220, 130, 180);
            case GREY   -> new Color(150, 150, 150);
        };
    }

    // To call by GameController
    public void applyClaimRouteMode(){
        claimRouteMode = true;
        JOptionPane.showMessageDialog(null, "Click a route to claim it.");
    }

    // --- GameListener ---

    @Override public void onGameStarted()  { repaint(); }
    @Override public void onMoveMade()     { repaint(); }
    @Override public void onTurnChanged()  { repaint(); }
    @Override public void onGameOver()     { repaint(); }
}