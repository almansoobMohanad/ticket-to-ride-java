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
    void deck_initializes44Cards() throws Exception {
        List<TrainCard> drawn = drawAll(44);
        assertEquals(44, drawn.size());
        assertNull(deck.drawCardFromDeck()); // deck now empty
    }

    @Test
    void deck_contains6OfEachColourCard() throws Exception {
        List<TrainCard> all = drawAll(44);
        for (CardType type : CardType.getAllCardTypes()) {
            if (!type.isLocomotive()) {
                long count = all.stream().filter(c -> c.getType().equals(type)).count();
                assertEquals(6, count, "Expected 6 " + type.getName() + " cards");
            }
        }
    }

    @Test
    void deck_contains8Locomotives() throws Exception {
        List<TrainCard> all = drawAll(44);
        long count = all.stream().filter(c -> c.getType().isLocomotive()).count();
        assertEquals(8, count);
    }

    @Test
    void drawCardFromDeck_returnsNonNullCard() throws Exception {
        assertNotNull(deck.drawCardFromDeck());
    }

    @Test
    void drawCardFromDeck_returnsNullWhenDeckAndDiscardEmpty() throws Exception {
        drawAll(44); // exhaust deck, discard pile stays empty
        assertNull(deck.drawCardFromDeck());
    }

    @Test
    void drawCardFromDeck_reshufflesDiscardPileWhenDeckEmpty() throws Exception {
        List<TrainCard> drawn = drawAll(44);
        for (TrainCard card : drawn) deck.discardCard(card);

        // Deck was empty — drawing should trigger reshuffle from discard pile
        assertNotNull(deck.drawCardFromDeck());
    }

    @Test
    void discardCard_allowsCardToBeRedrawnAfterReshuffle() throws Exception {
        TrainCard card = deck.drawCardFromDeck();
        deck.discardCard(card);
        drawAll(43); // draw remaining 43 cards, leaving discard with 1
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