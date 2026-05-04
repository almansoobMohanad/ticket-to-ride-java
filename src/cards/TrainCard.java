package cards;

/**
 * Represents a train card of a specific card type.
 */
public class TrainCard {
    private final CardType cardType;

    /**
     * Constructs a train card with the given card type.
     *
     * @param cardType the type of the train card
     */
    public TrainCard(CardType cardType) {
        this.cardType = cardType;
    }

    /**
     * Returns the type of this train card.
     *
     * @return the card type
     */
    public CardType getType() {
        return cardType;
    }

    /**
     * Returns a string representation of the train card.
     *
     * @return the string form of the card type
     */
    @Override
    public String toString() {
        return cardType.toString();
    }

} 
