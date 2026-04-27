package cards;

public class TrainCardDeck extends Deck<TrainCard> {

    public TrainCardDeck(int totalCardNum) {
        super(totalCardNum); // Total number of train cards in the deck
        initializeDeck();
        shuffleDeck();
    }

    private void initializeDeck() {

        for (CardType type : CardType.getAllCardTypes()) {
            if (type.isLocomotive()) {
                // Add 14 locomotive cards
                for (int i = 0; i < 14; i++) {
                    addCard(new TrainCard(type));
                }
            } else {
                // Add 12 of each colour card
                for (int i = 0; i < 12; i++) {
                    addCard(new TrainCard(type));
                }
            }
        }
    }
}
