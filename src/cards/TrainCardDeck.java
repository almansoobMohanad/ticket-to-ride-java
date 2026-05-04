package cards;


/**
 * Standard train card deck containing coloured cards and locomotives.
 * It initializes the full deck and shuffles it for gameplay.
 */
public class TrainCardDeck extends Deck<TrainCard> {

    private static final int COLOUR_CARD_COUNT     = 12;
    private static final int LOCOMOTIVE_CARD_COUNT = 14;
    private static final int DECK_SIZE             = 110; // 8 colours × 12 + 14 locomotives

    /**
     * Constructs the standard train card deck and shuffles it.
     */
    public TrainCardDeck() {
        super(DECK_SIZE);
        initializeDeck();
        shuffleDeck();
    }

    /**
     * Populates the deck with the required number of each card type.
     */
    private void initializeDeck() {
        for (CardType type : CardType.getAllCardTypes()) {
            int count = type.isLocomotive() ? LOCOMOTIVE_CARD_COUNT : COLOUR_CARD_COUNT;
            for (int i = 0; i < count; i++) {
                addCard(new TrainCard(type));
            }
        }
    }
}