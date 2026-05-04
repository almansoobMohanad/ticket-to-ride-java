package cards;

import java.util.List;

public class DestinationDeck extends Deck<DestinationCard> {

    public DestinationDeck(List<DestinationCard> cards) {
        super(cards.size());
        cards.forEach(this::addCard);
        shuffleDeck();
    }
}