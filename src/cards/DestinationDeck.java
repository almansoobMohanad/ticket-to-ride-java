package cards;

import java.util.List;

/**
 * Deck of destination cards built from a provided list and shuffled for play.
 */
public class DestinationDeck extends Deck<DestinationCard> {

    /**
     * Constructs a destination deck from the given cards and shuffles it.
     *
     * @param cards the destination cards to include in the deck
     */
    public DestinationDeck(List<DestinationCard> cards) {
        super(cards.size());
        cards.forEach(this::addCard);
        shuffleDeck();
    }
} 