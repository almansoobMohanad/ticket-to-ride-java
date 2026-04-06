public class DestinationDeck extends Deck{

    public DestinationDeck(int totalCardNum) {
        super(totalCardNum); // Total number of destination cards in the deck
    }

    private void initializeDeck(String city1, String city2, int points) {
        if (city1 == null || city2 == null || points <= 0) {
            addCard(new DestinationCard("Unknown", "Unknown", 0)); // Add a default card for invalid input
        } else {
            addCard(new DestinationCard(city1, city2, points));
        }
    }
}
