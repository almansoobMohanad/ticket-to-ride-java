package cards;

import view.ColorValue;

public final class CardType {

    public static final CardType ORANGE     = new CardType("ORANGE",     new ColorValue(255, 165, 0),   false);
    public static final CardType BLUE       = new CardType("BLUE",       new ColorValue(0, 0, 255),     false);
    public static final CardType PINK       = new CardType("PINK",       new ColorValue(255, 192, 203), false);
    public static final CardType WHITE      = new CardType("WHITE",      new ColorValue(255, 255, 255), false);
    public static final CardType YELLOW     = new CardType("YELLOW",     new ColorValue(255, 255, 0),   false);
    public static final CardType RED        = new CardType("RED",        new ColorValue(255, 0, 0),     false);
    public static final CardType BLACK      = new CardType("BLACK",      new ColorValue(0, 0, 0),       false);
    public static final CardType GREEN      = new CardType("GREEN",      new ColorValue(0, 128, 0),     false);
    public static final CardType LOCOMOTIVE = new CardType("LOCOMOTIVE", new ColorValue(128, 128, 128), true);

    private static final CardType[] ALL_TYPES = {
            ORANGE, BLUE, PINK, WHITE, YELLOW, RED, BLACK, GREEN, LOCOMOTIVE
    };


    private final String name;
    private final ColorValue color;
    private final boolean isLocomotive;

    private CardType(String name, ColorValue color, boolean isLocomotive) {
        this.name = name;
        this.color = color;
        this.isLocomotive = isLocomotive;
    }

    public String getName()        { return name; }
    public ColorValue getColor()   { return color; }
    public boolean isLocomotive()  { return isLocomotive; }

    public static CardType[] getAllCardTypes() {
        return ALL_TYPES.clone(); // Defensive copy — caller can't mutate the array
    }

    @Override
    public String toString() { return name; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        return name.equals(((CardType) obj).name);
    }

    @Override
    public int hashCode() { return name.hashCode(); }
}