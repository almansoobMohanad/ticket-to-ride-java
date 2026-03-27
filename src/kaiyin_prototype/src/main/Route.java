import java.awt.*;

public class Route {
    private City city1;
    private City city2;
    private int length;
    private Color color;
    private boolean claimed;

    public Route(City city1, City city2, int length, Color color) {
        this.city1 = city1;
        this.city2 = city2;
        this.length = length;
        this.color = color;
        this.claimed = false;
    }

    public City getCity1() {
        return city1;
    }

    public City getCity2() {
        return city2;
    }

    public int getLength() {
        return length;
    }

    public boolean isClaimed() {
        return claimed;
    }

    public void claim() {
        this.claimed = true;
    }

    public void draw(Graphics2D g2d) {
        if (!claimed) {
            g2d.setColor(Color.GRAY);
        } else {
            g2d.setColor(Color.BLUE);
        }
        g2d.setStroke(new BasicStroke(8));
        g2d.drawLine(city1.getX(), city1.getY(), city2.getX(), city2.getY());
    }

    public String getRouteName() {
        return city1.getName() + " to " + city2.getName();
    }
}
