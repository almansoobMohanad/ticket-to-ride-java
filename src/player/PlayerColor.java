package player;

import view.ColorValue;

/**
 * Represents one of the available player colours in the game.
 * Includes a display name and rendering colour value.
 */
public final class PlayerColor {
    public static final PlayerColor RED = new PlayerColor("Red", new ColorValue(255, 0, 0));
    public static final PlayerColor BLUE = new PlayerColor("Blue", new ColorValue(0, 0, 255));
    public static final PlayerColor GREEN = new PlayerColor("Green", new ColorValue(0, 128, 0));
    public static final PlayerColor YELLOW = new PlayerColor("Yellow", new ColorValue(255, 255, 0));

    private final String name;
    private final ColorValue color;

    private PlayerColor(String name, ColorValue color) {
        this.name = name;
        this.color = color;
    }

    /**
     * Returns the display name for this player colour.
     *
     * @return the colour name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the rendering colour for this player colour.
     *
     * @return the colour value
     */
    public ColorValue getColor() {
        return color;
    }

    /**
     * Returns the set of all supported player colours.
     *
     * @return an array containing every player colour
     */
    public static PlayerColor[] getAllPlayerColors() {
        return new PlayerColor[] {
                RED, BLUE, GREEN, YELLOW
        };
    }

    /**
     * Returns the display string for this player colour.
     *
     * @return the colour name
     */
    @Override
    public String toString() {
        return name;
    }

    /**
     * Checks equality based on the player colour name.
     *
     * @param obj the object to compare
     * @return true if the object is a PlayerColor with the same name
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PlayerColor playerColor = (PlayerColor) obj;
        return name.equals(playerColor.name);
    }

    /**
     * Returns the hash code for this player colour.
     *
     * @return the hash code based on the colour name
     */
    @Override
    public int hashCode() {
        return name.hashCode();
    }
} 
