import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GameBoard {
    private List<City> cities;
    private List<Route> routes;

    public GameBoard() {
        cities = new ArrayList<>();
        routes = new ArrayList<>();
        initializeBoard();
    }

    private void initializeBoard() {
        // Create cities
        City losAngeles = new City("Los Angeles", 100, 350);
        City sanFrancisco = new City("San Francisco", 80, 250);
        City portland = new City("Portland", 100, 150);
        City seattle = new City("Seattle", 120, 100);
        City denver = new City("Denver", 300, 300);
        City chicago = new City("Chicago", 500, 200);
        City newYork = new City("New York", 650, 150);
        City miami = new City("Miami", 650, 450);

        cities.add(losAngeles);
        cities.add(sanFrancisco);
        cities.add(portland);
        cities.add(seattle);
        cities.add(denver);
        cities.add(chicago);
        cities.add(newYork);
        cities.add(miami);

        // Create routes
        Route route1 = new Route(losAngeles, sanFrancisco, 3, Color.YELLOW);
        Route route2 = new Route(sanFrancisco, portland, 5, Color.GREEN);
        Route route3 = new Route(portland, seattle, 1, Color.GRAY);
        Route route4 = new Route(losAngeles, denver, 6, Color.RED);
        Route route5 = new Route(denver, chicago, 4, Color.ORANGE);
        Route route6 = new Route(chicago, newYork, 2, Color.WHITE);
        Route route7 = new Route(newYork, miami, 3, Color.PINK);

        routes.add(route1);
        routes.add(route2);
        routes.add(route3);
        routes.add(route4);
        routes.add(route5);
        routes.add(route6);
        routes.add(route7);
    }

    public List<City> getCities() {
        return cities;
    }

    public List<Route> getRoutes() {
        return routes;
    }

    public Route getRouteByIndex(int index) {
        if (index >= 0 && index < routes.size()) {
            return routes.get(index);
        }
        return null;
    }

    public void draw(Graphics2D g2d) {
        // Draw title
        g2d.setColor(new Color(139, 69, 19));
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("US Map - Ticket to Ride", 250, 40);

        // Draw all routes
        for (Route route : routes) {
            route.draw(g2d);
        }

        // Draw all cities
        for (City city : cities) {
            city.draw(g2d);
        }
    }
}
