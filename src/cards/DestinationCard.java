package cards;

import map.City;

/**
 * Represents a destination ticket connecting two cities and awarding points.
 */
public class DestinationCard {
    private final City city1;
    private final City city2;
    private final int points;

    /**
     * Constructs a destination card connecting two cities with a point value.
     *
     * @param city1 the first endpoint city
     * @param city2 the second endpoint city
     * @param points the points awarded for completing this destination
     */
    public DestinationCard(City city1, City city2, int points) {
        this.city1 = city1;
        this.city2 = city2;
        this.points = points;
    }

    /**
     * Returns the first city in the route.
     *
     * @return the first city
     */
    public City getCity1() {
        return city1;
    }

    /**
     * Returns the second city in the route.
     *
     * @return the second city
     */
    public City getCity2() {
        return city2;
    }

    /**
     * Returns the point value for this destination card.
     *
     * @return the destination card points
     */
    public int getPoints() {
        return points;
    }

    /**
     * Returns a text representation of the destination card.
     *
     * @return a string containing the cities and point value
     */
    @Override
    public String toString() {
        return city1 + " - " + city2 + " (" + points + " points)";
    }
} 
