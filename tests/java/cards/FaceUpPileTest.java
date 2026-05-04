package cards;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FaceUpPileTest {

    private TrainCardDeck deck;
    private FaceUpPile pile;

    @BeforeEach
    void setUp() {
        deck = new TrainCardDeck();
        pile = new FaceUpPile(deck);
    }

    @Test
    void constructor_initializes5Cards() {
        int nonNullCount = 0;
        for (int i = 0; i < 5; i++) {
            if (pile.getFaceUpCard(i) != null) nonNullCount++;
        }
        assertEquals(5, nonNullCount);
    }

    @Test
    void constructor_neverStartsWithThreeOrMoreLocomotives() {
        long locoCount = 0;
        for (int i = 0; i < 5; i++) {
            TrainCard card = pile.getFaceUpCard(i);
            if (card != null && card.getType().isLocomotive()) locoCount++;
        }
        assertTrue(locoCount < 3, "Face-up pile should never start with 3+ locomotives");
    }

    @Test
    void getFaceUpCard_returnsNonNullForValidIndex() {
        assertNotNull(pile.getFaceUpCard(0));
    }

    @Test
    void getFaceUpCard_throwsForNegativeIndex() {
        assertThrows(IllegalArgumentException.class, () -> pile.getFaceUpCard(-1));
    }

    @Test
    void getFaceUpCard_throwsForIndexFive() {
        assertThrows(IllegalArgumentException.class, () -> pile.getFaceUpCard(5));
    }

    @Test
    void drawFaceUpCard_returnsTheCardAtThatSlot() {
        TrainCard expected = pile.getFaceUpCard(2);
        TrainCard drawn = pile.drawFaceUpCard(2);
        assertEquals(expected, drawn);
    }

    @Test
    void drawFaceUpCard_refillsSlotAfterDraw() {
        pile.drawFaceUpCard(0);
        // Slot should be refilled from the deck — pile always maintains 5 cards
        assertNotNull(pile.getFaceUpCard(0));
    }

    @Test
    void drawFaceUpCard_throwsForOutOfBoundsIndex() {
        assertThrows(IllegalArgumentException.class, () -> pile.drawFaceUpCard(5));
    }

    @Test
    void drawFaceUpCard_pilesizeRemainsConsistentAfterMultipleDraws() {
        for (int i = 0; i < 5; i++) {
            pile.drawFaceUpCard(0);
        }
        int nonNullCount = 0;
        for (int i = 0; i < 5; i++) {
            if (pile.getFaceUpCard(i) != null) nonNullCount++;
        }
        // All slots should be refilled after each draw
        assertEquals(5, nonNullCount);
    }

    @Test
    void drawFaceUpCard_neverLeaves3OrMoreLocomotivesAfterRefill() {
        // Draw and refill several times and verify locomotive rule holds
        for (int draw = 0; draw < 10; draw++) {
            pile.drawFaceUpCard(0);
            long locoCount = 0;
            for (int i = 0; i < 5; i++) {
                TrainCard card = pile.getFaceUpCard(i);
                if (card != null && card.getType().isLocomotive()) locoCount++;
            }
            assertTrue(locoCount < 3,
                "Face-up pile must not have 3+ locomotives after draw " + draw);
        }
    }
}