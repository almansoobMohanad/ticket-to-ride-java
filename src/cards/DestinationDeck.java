package cards;

import map.City;

public class DestinationDeck extends Deck<DestinationCard>{

    public DestinationDeck(int totalCardNum) {
        super(totalCardNum); // Total number of destination cards in the deck
    }

    private void initializeDeck(City city1, City city2, int points) {
        if (city1 == null || city2 == null || points <= 0) {
            throw new IllegalArgumentException("Invalid destination card parameters.");
        } else {
            addCard(new DestinationCard(city1, city2, points));
        }
    }
}
