package map;

import player.Player;

/**
 * Represents a route between two cities on the game map.
 * A route may be claimed by a player and has a fixed colour and distance.
 */
public class Route {
    private final City cityA;
    private final City cityB;
    private final RouteColour colour;
    private Player playerClaim;
    private final int distance;

    private final int locomotiveRequired;

    /**
     * Constructs a standard route with no locomotive requirement.
     *
     * @param cityA    the first endpoint city
     * @param cityB    the second endpoint city
     * @param colour   the route colour or grey wild route
     * @param distance the number of cards required to claim this route
     */
    public Route(City cityA, City cityB, RouteColour colour, int distance) {
        this(cityA, cityB, colour, distance, 0);
    }

    /**
     * Constructs a route, optionally with a locomotive requirement for ferry routes.
     *
     * @param cityA               the first endpoint city
     * @param cityB               the second endpoint city
     * @param colour              the route colour or grey wild route
     * @param distance            total spaces on the route
     * @param locomotiveRequired  number of spaces requiring a Locomotive card (0 for normal routes)
     */
    public Route(City cityA, City cityB, RouteColour colour, int distance, int locomotiveRequired) {
        this.cityA = cityA;
        this.cityB = cityB;
        this.colour = colour;
        this.distance = distance;
        this.locomotiveRequired = locomotiveRequired;
        this.playerClaim = null;
    }

    /**
     * Returns whether this route has been claimed by a player.
     *
     * @return true if the route is already claimed
     */
    public boolean isClaimed() {
        return playerClaim != null;
    }

    /**
     * Returns the player who claimed this route.
     *
     * @return the claiming player, or null if unclaimed
     */
    public Player getPlayerClaim() {
        return playerClaim;
    }

    /**
     * Claims the route for the specified player.
     *
     * @param player the player claiming the route
     * @throws IllegalStateException if the route is already claimed
     */
    public void claim(Player player) {
        if (isClaimed()) {
            throw new IllegalStateException("Route is already claimed.");
        }
        this.playerClaim = player;
    }

    /**
     * Returns the first city endpoint of the route.
     *
     * @return the first city
     */
    public City getCityA() {
        return cityA;
    }

    /**
     * Returns the second city endpoint of the route.
     *
     * @return the second city
     */
    public City getCityB() {
        return cityB;
    }

    /**
     * Returns the colour of this route.
     *
     * @return the route colour
     */
    public RouteColour getColour() {
        return colour;
    }

    /**
     * Returns the length of the route measured in cards.
     *
     * @return the route distance
     */
    public int getDistance() {
        return distance;
    }

    /**
     * Returns whether this route is a ferry (crosses water and requires Locomotives).
     *
     * @return true if at least one space requires a Locomotive card
     */
    public boolean isFerry() {
        return locomotiveRequired > 0;
    }

    /**
     * Returns the number of spaces on this route that require a Locomotive card.
     * Returns 0 for standard routes.
     *
     * @return the locomotive requirement
     */
    public int getLocomotiveRequired() {
        return locomotiveRequired;
    }
}