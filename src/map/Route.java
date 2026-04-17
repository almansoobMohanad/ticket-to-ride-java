package Map;

import Player.Player;

public class Route {
    private City c_start;
    private City c_stop;
    private RouteColour colour;
    private Player player_claim;
    private int distance;

    public Route(City c_start, City c_stop, RouteColour colour, int distance) {
        this.c_start = c_start;
        this.c_stop = c_stop;
        this.colour = colour;
        this.distance = distance;
        this.player_claim = null;
    }

    public boolean isClaimed() {
        return player_claim != null;
    }

    public Player get_player_claim() {
        return player_claim;
    }

    public void claim(Player player) {
        if (isClaimed()) {
            throw new IllegalStateException("Route is already claimed.");
        }
        this.player_claim = player;
    }

    public City getC_start() {
        return c_start;
    }

    public City getC_stop() {
        return c_stop;
    }

    public RouteColour getColour() {
        return colour;
    }

    public int getDistance() {
        return distance;
    }
}