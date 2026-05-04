package map;

import java.util.Objects;

/**
 * Represents a map city with a name and screen coordinates.
 */
public class City {

    private final String name;
    private final int xPosition;
    private final int yPosition;

    /**
     * Constructs a city with the specified name and coordinates.
     *
     * @param name the city name
     * @param xPosition the x-coordinate used for rendering
     * @param yPosition the y-coordinate used for rendering
     */
    public City(String name, int xPosition, int yPosition) {
        this.name = name;
        this.xPosition = xPosition;
        this.yPosition = yPosition;
    }

    /**
     * Returns the city name.
     *
     * @return the city name
     */
    public String getName() {
        return name;
    }

    /**
     * Compares this city to another object for equality.
     * Equality is based on city name only.
     *
     * @param obj the object to compare
     * @return true if the other object is a city with the same name
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        City city = (City) obj;
        return name.equals(city.name);
    }

    /**
     * Returns the x-coordinate of the city.
     *
     * @return the x position
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Returns the y-coordinate of the city.
     *
     * @return the y position
     */
    public int getYPosition() {
        return yPosition;
    }

    /**
     * Returns the hash code for this city.
     *
     * @return the hash code based on city name
     */
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    /**
     * Returns the display string for the city.
     *
     * @return the city name
     */
    @Override
    public String toString() {
        return name;
    }
}
