package view;

import java.awt.*;

/**
 * Represents an RGB colour value for display purposes.
 */
public final class ColorValue {
    private final int red;
    private final int green;
    private final int blue;

    /**
     * Constructs a color with the specified RGB components.
     *
     * @param red the red component (0-255)
     * @param green the green component (0-255)
     * @param blue the blue component (0-255)
     */
    public ColorValue(int red, int green, int blue) {
        this.red = red;
        this.green = green;
        this.blue = blue;
    }

    /**
     * Returns the red component of this colour.
     *
     * @return the red value (0-255)
     */
    public int getRed() {
        return red;
    }

    /**
     * Returns the green component of this colour.
     *
     * @return the green value (0-255)
     */
    public int getGreen() {
        return green;
    }

    /**
     * Returns the blue component of this colour.
     *
     * @return the blue value (0-255)
     */
    public int getBlue() {
        return blue;
    }

    /**
     * Converts this colour to an AWT Color object.
     *
     * @return the corresponding AWT Color
     */
    public Color toAwtColor() {
        return new Color(red, green, blue);
    }
}
