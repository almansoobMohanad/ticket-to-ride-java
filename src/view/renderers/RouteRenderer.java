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

    /**
     * Constructs a route renderer with the provided city position mappings.
     *
     * @param cityPositions map of city names to their screen coordinates
     */
    public RouteRenderer(Map<String, Point> cityPositions) {
        this.cityPositions = cityPositions;
    }

    /**
     * Draws all routes on the given graphics context.
     * Highlighted (hovered) unclaimed routes appear brighter.
     *
     * @param g2d the graphics context to draw on
     * @param routes the list of routes to draw
     * @param hoveredRoute the route currently hovered, or null
     */
    public void drawRoutes(Graphics2D g2d, List<Route> routes, Route hoveredRoute) {
        for (Route route : routes) {
            drawSingleRoute(g2d, route, hoveredRoute);
        }
    }

    /**
     * Draws a single route, either as claimed (railroad tracks) or unclaimed (coloured segments).
     *
     * @param g2d the graphics context to draw on
     * @param route the route to draw
     * @param hoveredRoute the route currently hovered for highlighting
     */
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

    /**
     * Determines the display color for a route.
     * Claimed routes use the player's color; unclaimed routes use their inherent color.
     *
     * @param route the route to determine the color for
     * @return the color to draw the route with
     */
    private Color determineRouteColor(Route route) {
        return route.isClaimed()
            ? route.getPlayerClaim().getPlayerColour().getColor().toAwtColor()
            : route.getColour().getColor().toAwtColor();
    }

    /**
     * Draws a claimed route as parallel railroad tracks with cross rungs.
     *
     * @param g2d the graphics context to draw on
     * @param x1 the x coordinate of the first city
     * @param y1 the y coordinate of the first city
     * @param x2 the x coordinate of the second city
     * @param y2 the y coordinate of the second city
     * @param color the player's color
     */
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

    /**
     * Draws an unclaimed route as a thick line with circular train car segments.
     *
     * @param g2d the graphics context to draw on
     * @param a the position of the first city
     * @param b the position of the second city
     * @param route the route providing segment count
     * @param color the route's color
     */
    private void drawUnclaimedRoute(Graphics2D g2d, Point a, Point b, Route route, Color color) {
        if (route.isFerry()) {
            // Draw a wider blue outline first so it peeks around the route colour,
            // giving an unmistakable "water crossing" visual indicator.
            g2d.setColor(new Color(70, 160, 220));
            g2d.setStroke(new BasicStroke(18, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2d.drawLine(a.x, a.y, b.x, b.y);
        }
        g2d.setColor(color);
        g2d.setStroke(new BasicStroke(12, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.drawLine(a.x, a.y, b.x, b.y);
        drawSegments(g2d, a, b, route.getDistance(), route.getLocomotiveRequired(), color);
    }

    private static final Color LOCO_FILL   = new Color(255, 210, 50);
    private static final Color LOCO_BORDER = new Color(180, 130, 0);

    /**
     * Draws train car segments on an unclaimed route.
     * Each segment is a pair of concentric circles centered along the route.
     * The first {@code locoRequired} segments are rendered in gold to indicate
     * that a Locomotive card is required for that space.
     *
     * @param g2d         the graphics context to draw on
     * @param a           the position of the first city
     * @param b           the position of the second city
     * @param count       the number of train car segments to draw
     * @param locoRequired the number of leading segments that require a Locomotive
     * @param color       the base color for non-locomotive segments
     */
    private void drawSegments(Graphics2D g2d, Point a, Point b, int count, int locoRequired, Color color) {
        for (int i = 0; i < count; i++) {
            double t1 = (double) i / count;
            double t2 = (double)(i + 1) / count;

            int x1 = (int)(a.x + t1 * (b.x - a.x));
            int y1 = (int)(a.y + t1 * (b.y - a.y));
            int x2 = (int)(a.x + t2 * (b.x - a.x));
            int y2 = (int)(a.y + t2 * (b.y - a.y));

            int mx = (x1 + x2) / 2;
            int my = (y1 + y2) / 2;

            boolean isLocoSlot = i < locoRequired;
            Color fill   = isLocoSlot ? LOCO_FILL   : color;
            Color border = isLocoSlot ? LOCO_BORDER : color.darker();

            g2d.setColor(border);
            g2d.fillOval(mx - 8, my - 8, 16, 16);
            g2d.setColor(fill);
            g2d.fillOval(mx - 6, my - 6, 12, 12);
        }
    }
}
