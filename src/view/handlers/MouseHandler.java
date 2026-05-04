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

    public MouseHandler(BoardPanel boardPanel) {
        this.boardPanel = boardPanel;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Route route = findRouteAt(boardPanel.getModel().getRoutes(), boardPanel.getCityPositions(), e.getX(), e.getY());
        if (route != null) {
            boardPanel.handleRouteClick(route);
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        Route route = findRouteAt(boardPanel.getModel().getRoutes(), boardPanel.getCityPositions(), e.getX(), e.getY());
        boardPanel.handleRouteHover(route);
    }

    private Route findRouteAt(List<Route> routes, Map<String, Point> cityPositions, int x, int y) {
        for (Route route : routes) {
            if (isNearRoute(cityPositions, x, y, route)) {
                return route;
            }
        }
        return null;
    }

    private boolean isNearRoute(Map<String, Point> cityPositions, int x, int y, Route route) {
        Point a = cityPositions.get(route.getCityA().getName());
        Point b = cityPositions.get(route.getCityB().getName());
        if (a == null || b == null) return false;

        double dist = pointToLineDistance(x, y, a.x, a.y, b.x, b.y);
        return dist < 10;
    }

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
