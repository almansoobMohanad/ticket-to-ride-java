package cards;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;

public abstract class Deck<T> {
    protected ArrayDeque<T> cards;
    protected ArrayList<T> discardPile;

    public Deck(int totalCardNum) {
        cards = new ArrayDeque<>(totalCardNum);
        discardPile = new ArrayList<>(totalCardNum);
    }

    public void addCard(T card) {
        cards.addLast(card);
    }

    public T drawCardFromDeck() {
        if (cards.isEmpty()) {
            cards.addAll(discardPile);
            discardPile.clear();
            shuffleDeck();
        }
        return cards.pollFirst();
    }

    public void discardCard(T card) {
        discardPile.add(card);
    }

    public void shuffleDeck() {
        // Shuffle the cards in the deck using Collections.shuffle
        // it shuffles the cards inside the deck, not the discard pile
        ArrayList<T> tempList = new ArrayList<>(cards);
        Collections.shuffle(tempList);
        cards.clear();
        cards.addAll(tempList);
    }
}
