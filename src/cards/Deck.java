package cards;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Generic deck container for cards with draw, discard, and shuffle semantics.
 * Subclasses provide concrete card initialization and card type details.
 */
public abstract class Deck<T> {
    protected ArrayDeque<T> cards;
    protected ArrayList<T> discardPile;

    /**
     * Creates a new deck with the specified initial capacity.
     *
     * @param totalCardNum the expected number of cards in the deck
     */
    public Deck(int totalCardNum) {
        cards = new ArrayDeque<>(totalCardNum);
        discardPile = new ArrayList<>(totalCardNum);
    }

    /**
     * Adds a card to the bottom of the deck.
     *
     * @param card the card to add
     */
    public void addCard(T card) {
        cards.addLast(card);
    }

    /**
     * Draws the top card from the deck, reshuffling if the deck is empty.
     *
     * @return the next card from the deck, or null if the deck is empty after reshuffle
     */
    public T drawCardFromDeck() throws Exception {
        if (cards.isEmpty()) {
            cards.addAll(discardPile);
            discardPile.clear();
            shuffleDeck();
        }
        T card = cards.peekFirst();
        if (card == null) {
            throw new Exception("Deck is empty - no cards available"); // No cards left to draw
        }
        return cards.pollFirst();
    }

    /**
     * Discards a card into the discard pile.
     *
     * @param card the card to discard
     */
    public void discardCard(T card) {
        discardPile.add(card);
    }

    /**
     * Shuffles the current deck cards, leaving the discard pile unchanged.
     */
    public void shuffleDeck() {
        // Shuffle the cards in the deck using Collections.shuffle
        // it shuffles the cards inside the deck, not the discard pile
        ArrayList<T> tempList = new ArrayList<>(cards);
        Collections.shuffle(tempList);
        cards.clear();
        cards.addAll(tempList);
    }
} 
