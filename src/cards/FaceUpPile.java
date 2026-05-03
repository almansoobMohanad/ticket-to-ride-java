package cards;

public class FaceUpPile {

    private final int MAX_FACE_UP_CARDS = 5;
    private final TrainCardDeck trainCardDeck;
    private final TrainCard[] faceUpCards;

    public FaceUpPile(TrainCardDeck trainCardDeck) {
        this.trainCardDeck = trainCardDeck;
        this.faceUpCards = new TrainCard[MAX_FACE_UP_CARDS];
        initializeFaceUpCards();
    }

    private void initializeFaceUpCards() {
        TrainCard[] tempFaceUpCards = new TrainCard[MAX_FACE_UP_CARDS];

        while (true) {
            // Draw 5 cards for the face-up pile
            for (int i = 0; i < MAX_FACE_UP_CARDS; i++) {
                tempFaceUpCards[i] = trainCardDeck.drawCardFromDeck();
            }

            // If there are 3 or more locomotive cards, return them to the deck and reshuffle
            // If there are fewer than 3 locomotive cards, set them as the face-up cards
            if (!hasThreeOrMoreLocomotives(tempFaceUpCards)) {
                System.arraycopy(tempFaceUpCards, 0, faceUpCards, 0, MAX_FACE_UP_CARDS);
                break;
            }

            for (TrainCard card : tempFaceUpCards) {
                    trainCardDeck.discardCard(card);
            }
                trainCardDeck.shuffleDeck();
        }
    }

    private boolean hasThreeOrMoreLocomotives(TrainCard[] faceUpCards) {
        int locomotiveCount = 0;
        for (TrainCard card : faceUpCards) {
            if (card != null && card.getType().isLocomotive()) {
                locomotiveCount++;
            }
        }
        return locomotiveCount >= 3;
    }

    private void locomotiveCheckAndRefill() {
        if (hasThreeOrMoreLocomotives(faceUpCards)) {
            // Return all face-up cards to the deck and reshuffle
            for (TrainCard card : faceUpCards) {
                if (card != null) {
                    trainCardDeck.discardCard(card);
                }
            }
            trainCardDeck.shuffleDeck();
            initializeFaceUpCards(); // Reinitialize the face-up cards
        }
    }

    public TrainCard getFaceUpCard(int index) {
        if (index < 0 || index >= MAX_FACE_UP_CARDS) {
            throw new IllegalArgumentException("Invalid index for face-up cards.");
        }
        return faceUpCards[index];
    }

    public TrainCard[] getFaceUpCards() {
        return faceUpCards;
    }

    public TrainCard drawFaceUpCard(int index) {
        if (index < 0 || index >= MAX_FACE_UP_CARDS) {
            throw new IllegalArgumentException("Invalid index for face-up cards.");
        }
        TrainCard drawnCard = faceUpCards[index];
        faceUpCards[index] = null; // Mark the slot as empty
        refillFaceUpCard(index); // Refill the drawn card immediately
        locomotiveCheckAndRefill(); // Check for 3 or more locomotives and reshuffle if necessary
        return drawnCard;
    }

    private void refillFaceUpCard(int index) {
        if (index < 0 || index >= MAX_FACE_UP_CARDS) {
            throw new IllegalArgumentException("Invalid index for face-up cards.");
        }
        if (faceUpCards[index] == null) {
            faceUpCards[index] = trainCardDeck.drawCardFromDeck();
        }
    }
}
