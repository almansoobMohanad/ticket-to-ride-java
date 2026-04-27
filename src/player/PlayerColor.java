package player;

import view.ColorValue;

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

    public String getName() {
        return name;
    }

    public ColorValue getColor() {
        return color;
    }

    public static PlayerColor[] getAllPlayerColors() {
        return new PlayerColor[] {
                RED, BLUE, GREEN, YELLOW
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
        PlayerColor playerColor = (PlayerColor) obj;
        return name.equals(playerColor.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
