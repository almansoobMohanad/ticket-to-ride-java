package cards;

import view.ColorValue;

/**
 * Represents a train card colour type used in the game.
 * This includes the standard coloured cards as well as the locomotive wild card.
 */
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

    /**
     * Constructs a card type with the provided name, colour, and locomotive flag.
     *
     * @param name the identifier for the card type
     * @param color the display color associated with the card type
     * @param isLocomotive true if the card type represents a locomotive wild card
     */
    private CardType(String name, ColorValue color, boolean isLocomotive) {
        this.name = name;
        this.color = color;
        this.isLocomotive = isLocomotive;
    }

    /**
     * Returns the name of this card type.
     *
     * @return the card type name
     */
    public String getName()        { return name; }

    /**
     * Returns the display color associated with this card type.
     *
     * @return the card type color
     */
    public ColorValue getColor()   { return color; }

    /**
     * Indicates whether the card type is a locomotive.
     *
     * @return true if this card type is a locomotive wild card
     */
    public boolean isLocomotive()  { return isLocomotive; }

    /**
     * Returns a defensive copy of all available card types.
     *
     * @return an array containing every card type
     */
    public static CardType[] getAllCardTypes() {
        return ALL_TYPES.clone(); // Defensive copy — caller can't mutate the array
    }

    /**
     * Returns the string representation of this card type.
     *
     * @return the card type name
     */
    @Override
    public String toString() { return name; }

    /**
     * Checks equality based on the card type name.
     *
     * @param obj the object to compare
     * @return true if the specified object is a CardType with the same name
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        return name.equals(((CardType) obj).name);
    }

    /**
     * Returns the hash code for this card type based on its name.
     *
     * @return the hash code for this card type
     */
    @Override
    public int hashCode() { return name.hashCode(); }
}