package map;

import view.ColorValue;

public final class RouteColour {
    public static final RouteColour ORANGE = new RouteColour("ORANGE", new ColorValue(255, 165, 0), false);
    public static final RouteColour BLUE = new RouteColour("BLUE", new ColorValue(0, 0, 255), false);
    public static final RouteColour PINK = new RouteColour("PINK", new ColorValue(255, 192, 203), false);
    public static final RouteColour WHITE = new RouteColour("WHITE", new ColorValue(255, 255, 255), false);
    public static final RouteColour YELLOW = new RouteColour("YELLOW", new ColorValue(255, 255, 0), false);
    public static final RouteColour RED = new RouteColour("RED", new ColorValue(255, 0, 0), false);
    public static final RouteColour BLACK = new RouteColour("BLACK", new ColorValue(0, 0, 0), false);
    public static final RouteColour GREEN = new RouteColour("GREEN", new ColorValue(0, 128, 0), false);
    public static final RouteColour GREY = new RouteColour("GREY", new ColorValue(150, 150, 150), true);

    private final String name;
    private final ColorValue color;
    private final boolean isWild;

    private RouteColour(String name, ColorValue color, boolean isWild) {
        this.name = name;
        this.color = color;
        this.isWild = isWild;
    }

    public String getName() {
        return name;
    }

    public ColorValue getColor() {
        return color;
    }

    public boolean isWild() {
        return isWild;
    }

    public static RouteColour[] getAllRouteColours() {
        return new RouteColour[] {
            ORANGE, BLUE, PINK, WHITE, YELLOW, RED, BLACK, GREEN, GREY
        };
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        RouteColour routeColour = (RouteColour) obj;
        return name.equals(routeColour.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}