package view.renderers;

import map.Route;

import java.awt.*;
import java.util.List;
import java.util.Map;

/**
 * Handles route drawing logic.
 * Separated for better testability and modularity.
 */
public class RouteRenderer {
    private final Map<String, Point> cityPositions;

    public RouteRenderer(Map<String, Point> cityPositions) {
        this.cityPositions = cityPositions;
    }

    public void drawRoutes(Graphics2D g2d, List<Route> routes, Route hoveredRoute) {
        for (Route route : routes) {
            drawSingleRoute(g2d, route, hoveredRoute);
        }
    }

    private void drawSingleRoute(Graphics2D g2d, Route route, Route hoveredRoute) {
        Point a = cityPositions.get(route.getCityA().getName());
        Point b = cityPositions.get(route.getCityB().getName());
        if (a == null || b == null) return;

        Color routeColor = determineRouteColor(route);
        if (route == hoveredRoute && !route.isClaimed()) {
            routeColor = routeColor.brighter();
        }

        if (route.isClaimed()) {
            drawClaimedRoute(g2d, a.x, a.y, b.x, b.y, routeColor);
        } else {
            drawUnclaimedRoute(g2d, a, b, route, routeColor);
        }
    }

    private Color determineRouteColor(Route route) {
        return route.isClaimed()
            ? route.getPlayerClaim().getPlayerColour().getColor().toAwtColor()
            : route.getColour().getColor().toAwtColor();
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

    private void drawUnclaimedRoute(Graphics2D g2d, Point a, Point b, Route route, Color color) {
        g2d.setColor(color);
        g2d.setStroke(new BasicStroke(12, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.drawLine(a.x, a.y, b.x, b.y);
        drawSegments(g2d, a, b, route.getDistance(), color);
    }

    private void drawSegments(Graphics2D g2d, Point a, Point b, int count, Color color) {
        for (int i = 0; i < count; i++) {
            double t1 = (double) i / count;
            double t2 = (double)(i + 1) / count;

            int x1 = (int)(a.x + t1 * (b.x - a.x));
            int y1 = (int)(a.y + t1 * (b.y - a.y));
            int x2 = (int)(a.x + t2 * (b.x - a.x));
            int y2 = (int)(a.y + t2 * (b.y - a.y));

            int mx = (x1 + x2) / 2;
            int my = (y1 + y2) / 2;

            g2d.setColor(color.darker());
            g2d.fillOval(mx - 8, my - 8, 16, 16);
            g2d.setColor(color);
            g2d.fillOval(mx - 6, my - 6, 12, 12);
        }
    }
}
