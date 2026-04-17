package cards;

import java.util.ArrayList;

public class TrainCardDeck extends Deck<TrainCard> {
    private final ArrayList<Card> faceUpCards;

    final int MAX_FACE_UP_CARDS = 5;

    public TrainCardDeck(int totalCardNum) {
        super(totalCardNum); // Total number of train cards in the deck
        faceUpCards = new ArrayList<>(MAX_FACE_UP_CARDS);
        initializeDeck();
        initializeFaceUpCards();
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

    public void initializeFaceUpCards() {
        for (int i = 0; i < MAX_FACE_UP_CARDS; i++) {
            faceUpCards.add(this.drawCardFromDeck());
        }
    }

    @Override
    public TrainCard drawCardFromDeck() {
        return (TrainCard) super.drawCardFromDeck();
    }

    public ArrayList<Card> getFaceUpCards() {
        return faceUpCards;
    }

    public TrainCard drawFaceUpCard(int index) {
        if (index < 0 || index >= faceUpCards.size()) {
            throw new IllegalArgumentException("Invalid index for face-up cards.");
        }
        TrainCard drawnCard = (TrainCard) faceUpCards.get(index);
        faceUpCards.set(index, null);
        return drawnCard;
    }

    public void refillFaceUpCard() {
        for (int i = 0; i < faceUpCards.size(); i++) {
            if (faceUpCards.get(i) == null) {
                faceUpCards.set(i, this.drawCardFromDeck());
            }
        }
    }
}
