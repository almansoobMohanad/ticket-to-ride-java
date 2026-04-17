package Cards;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;

public abstract class Deck {
    protected ArrayDeque<Card> cards;
    protected ArrayList<Card> discardPile;

    public Deck(int totalCardNum) {
        cards = new ArrayDeque<>(totalCardNum);
        discardPile = new ArrayList<>(totalCardNum);
    }

    public void addCard(Card card) {
        cards.addLast(card);
    }

    public Card drawCardFromDeck() {
        if (cards.isEmpty()) {
            cards.addAll(discardPile);
            discardPile.clear();
            shuffleDeck();
        }
        return cards.pollFirst();
    }

    public void discardCard(Card card) {
        discardPile.addLast(card);
    }

    @Deprecated(forRemoval = true)
    private void reshuffleDiscardPile() {
        if (discardPile.isEmpty()) {
            throw new IllegalStateException("No cards left to draw or reshuffle.");
        } else {
            Collections.shuffle(discardPile);
        }

        while (!discardPile.isEmpty()) {
            cards.addLast(discardPile.removeLast());
        }
    }

    private void shuffleDeck() {
        ArrayList<Card> tempList = new ArrayList<>(cards);
        Collections.shuffle(tempList);
        cards.clear();
        cards.addAll(tempList);
    }
}
