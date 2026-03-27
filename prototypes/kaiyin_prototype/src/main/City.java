import java.awt.*;

public class City {
    private String name;
    private int x;
    private int y;

    public City(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void draw(Graphics2D g2d) {
        // Draw city circle
        g2d.setColor(new Color(139, 0, 0));
        g2d.fillOval(x - 10, y - 10, 20, 20);
        g2d.setColor(Color.WHITE);
        g2d.fillOval(x - 7, y - 7, 14, 14);

        // Draw city name
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        g2d.drawString(name, x + 15, y + 5);
    }
}
