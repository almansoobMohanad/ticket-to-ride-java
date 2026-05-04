package cards;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TrainCardDeckTest {

    private TrainCardDeck deck;

    @BeforeEach
    void setUp() {
        deck = new TrainCardDeck();
    }

    @Test
    void deck_initializes110Cards() throws Exception {
        List<TrainCard> drawn = drawAll(110);
        assertEquals(110, drawn.size());
        assertNull(deck.drawCardFromDeck()); // deck now empty
    }

    @Test
    void deck_contains12OfEachColourCard() throws Exception {
        List<TrainCard> all = drawAll(110);
        for (CardType type : CardType.getAllCardTypes()) {
            if (!type.isLocomotive()) {
                long count = all.stream().filter(c -> c.getType().equals(type)).count();
                assertEquals(12, count, "Expected 12 " + type.getName() + "cards");
            }
        }
    }

    @Test
    void deck_contains14Locomotives() throws Exception {
        List<TrainCard> all = drawAll(110);
        long count = all.stream().filter(c -> c.getType().isLocomotive()).count();
        assertEquals(14, count);
    }

    @Test
    void drawCardFromDeck_returnsNonNullCard() throws Exception {
        assertNotNull(deck.drawCardFromDeck());
    }

    @Test
    void drawCardFromDeck_returnsNullWhenDeckAndDiscardEmpty() throws Exception {
        drawAll(110); // exhaust deck, discard pile stays empty
        assertNull(deck.drawCardFromDeck());
    }

    @Test
    void drawCardFromDeck_reshufflesDiscardPileWhenDeckEmpty() throws Exception {
        List<TrainCard> drawn = drawAll(110);
        for (TrainCard card : drawn) deck.discardCard(card);

        // Deck was empty — drawing should trigger reshuffle from discard pile
        assertNotNull(deck.drawCardFromDeck());
    }

    @Test
    void discardCard_allowsCardToBeRedrawnAfterReshuffle() throws Exception {
        TrainCard card = deck.drawCardFromDeck();
        deck.discardCard(card);
        drawAll(109); // draw remaining 109 cards, leaving discard with 1
        // Now deck is empty, discard has 1 card — next draw should reshuffle
        assertNotNull(deck.drawCardFromDeck());
    }

    // --- Helper ---

    private List<TrainCard> drawAll(int count) throws Exception {
        List<TrainCard> drawn = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            TrainCard card = deck.drawCardFromDeck();
            if (card != null) drawn.add(card);
        }
        return drawn;
    }
}