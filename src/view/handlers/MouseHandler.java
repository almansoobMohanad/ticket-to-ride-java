package view.handlers;

import map.Route;
import view.BoardPanel;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.Map;

/**
 * Handles mouse interactions for the board panel.
 * Separated for better testability and modularity.
 */
public class MouseHandler extends MouseAdapter {
    private final BoardPanel boardPanel;

    /**
     * Constructs a mouse handler for the given board panel.
     *
     * @param boardPanel the board panel to handle events for
     */
    public MouseHandler(BoardPanel boardPanel) {
        this.boardPanel = boardPanel;
    }

    /**
     * Handles mouse click events, delegating to the board if a route is clicked.
     *
     * @param e the mouse event
     */
    @Override
    public void mouseClicked(MouseEvent e) {
        Route route = findRouteAt(boardPanel.getModel().getRoutes(), boardPanel.getCityPositions(), e.getX(), e.getY());
        if (route != null) {
            boardPanel.handleRouteClick(route);
        }
    }

    /**
     * Handles mouse move events, updating the hovered route for highlighting.
     *
     * @param e the mouse event
     */
    @Override
    public void mouseMoved(MouseEvent e) {
        Route route = findRouteAt(boardPanel.getModel().getRoutes(), boardPanel.getCityPositions(), e.getX(), e.getY());
        boardPanel.handleRouteHover(route);
    }

    /**
     * Finds the route under the given cursor position using collision detection.
     *
     * @param routes the list of routes to check
     * @param cityPositions map of city names to screen coordinates
     * @param x the x coordinate of the cursor
     * @param y the y coordinate of the cursor
     * @return the route at the cursor, or null if none found
     */
    private Route findRouteAt(List<Route> routes, Map<String, Point> cityPositions, int x, int y) {
        for (Route route : routes) {
            if (isNearRoute(cityPositions, x, y, route)) {
                return route;
            }
        }
        return null;
    }

    /**
     * Checks if a cursor position is within clickable distance of a route.
     *
     * @param cityPositions map of city names to screen coordinates
     * @param x the x coordinate of the cursor
     * @param y the y coordinate of the cursor
     * @param route the route to check
     * @return true if the cursor is within 10 pixels of the route
     */
    private boolean isNearRoute(Map<String, Point> cityPositions, int x, int y, Route route) {
        Point a = cityPositions.get(route.getCityA().getName());
        Point b = cityPositions.get(route.getCityB().getName());
        if (a == null || b == null) return false;

        double dist = pointToLineDistance(x, y, a.x, a.y, b.x, b.y);
        return dist < 10;
    }

    /**
     * Calculates the perpendicular distance from a point to a line segment.
     * Uses projection to handle endpoints correctly.
     *
     * @param px the point's x coordinate
     * @param py the point's y coordinate
     * @param x1 the first endpoint's x coordinate
     * @param y1 the first endpoint's y coordinate
     * @param x2 the second endpoint's x coordinate
     * @param y2 the second endpoint's y coordinate
     * @return the shortest distance to the line segment
     */
    private double pointToLineDistance(int px, int py, int x1, int y1, int x2, int y2) {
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
}
