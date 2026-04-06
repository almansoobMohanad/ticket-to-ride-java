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

    public Card drawCard() {
        if (cards.isEmpty()) {
            reshuffleDiscardPile();
        }
        return cards.pollFirst();
    }

    public void discardCard(Card card) {
        discardPile.addLast(card);
    }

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
}
