package cards;

public class TrainCardDeck extends Deck<TrainCard> {

    public TrainCardDeck(int totalCardNum) {
        super(totalCardNum); // Total number of train cards in the deck
        initializeDeck();
        shuffleDeck();
    }

    private void initializeDeck() {
        // Add 12 of each color card (8 colors)
        for (CardType type : CardType.values()) {
            if (type != CardType.LOCOMOTIVE) { // Exclude locomotives for now
                for (int i = 0; i < 12; i++) {
                    addCard(new TrainCard(type));
                }
            }
        }
        // Add 14 locomotive cards
        for (int i = 0; i < 14; i++) {
            addCard(new TrainCard(CardType.LOCOMOTIVE));
        }
    }

    @Override
    public TrainCard drawCardFromDeck() {
        return super.drawCardFromDeck();
    }
}
