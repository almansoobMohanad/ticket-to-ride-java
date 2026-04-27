package view;

import java.awt.*;

public final class ColorValue {
    private final int red;
    private final int green;
    private final int blue;

    public ColorValue(int red, int green, int blue) {
        this.red = red;
        this.green = green;
        this.blue = blue;
    }

    public int getRed() {
        return red;
    }

    public int getGreen() {
        return green;
    }

    public int getBlue() {
        return blue;
    }

    public Color toAwtColor() {
        return new Color(red, green, blue);
    }
}
