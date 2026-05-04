package cards;


public class TrainCardDeck extends Deck<TrainCard> {

    private static final int COLOUR_CARD_COUNT     = 12;
    private static final int LOCOMOTIVE_CARD_COUNT = 14;
    private static final int DECK_SIZE             = 110; // 8 colours × 12 + 14 locomotives

    public TrainCardDeck() {
        super(DECK_SIZE);
        initializeDeck();
        shuffleDeck();
    }

    private void initializeDeck() {
        for (CardType type : CardType.getAllCardTypes()) {
            int count = type.isLocomotive() ? LOCOMOTIVE_CARD_COUNT : COLOUR_CARD_COUNT;
            for (int i = 0; i < count; i++) {
                addCard(new TrainCard(type));
            }
        }
    }
}