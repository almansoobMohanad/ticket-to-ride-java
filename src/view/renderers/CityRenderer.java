package view.renderers;

import java.awt.*;
import java.util.Map;

/**
 * Handles city drawing logic.
 * Separated for better testability and modularity.
 */
public class CityRenderer {
    private final Map<String, Point> cityPositions;

    public CityRenderer(Map<String, Point> cityPositions) {
        this.cityPositions = cityPositions;
    }

    public void drawCities(Graphics2D g2d) {
        for (Map.Entry<String, Point> entry : cityPositions.entrySet()) {
            drawCity(g2d, entry.getKey(), entry.getValue());
        }
    }

    private void drawCity(Graphics2D g2d, String name, Point pos) {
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
