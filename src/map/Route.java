package map;

import player.Player;

public class Route {
    private final City cityA;
    private final City cityB;
    private final RouteColour colour;
    private Player playerClaim;
    private final int distance;

    public Route(City cityA, City cityB, RouteColour colour, int distance) {
        this.cityA = cityA;
        this.cityB = cityB;
        this.colour = colour;
        this.distance = distance;
        this.playerClaim = null;
    }

    public boolean isClaimed() {
        return playerClaim != null;
    }

    public Player getPlayerClaim() {
        return playerClaim;
    }

    public void claim(Player player) {
        if (isClaimed()) {
            throw new IllegalStateException("Route is already claimed.");
        }
        this.playerClaim = player;
    }

    public City getCityA() {
        return cityA;
    }

    public City getCityB() {
        return cityB;
    }

    public RouteColour getColour() {
        return colour;
    }

    public int getDistance() {
        return distance;
    }
}