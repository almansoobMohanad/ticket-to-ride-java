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
        int locomotiveCount = 0;

        while (true) {
            // Draw 5 cards for the face-up pile
            for (int i = 0; i < MAX_FACE_UP_CARDS; i++) {
                tempFaceUpCards[i] = trainCardDeck.drawCardFromDeck();
                // Count the number of locomotive cards drawn
                if (tempFaceUpCards[i].getType() == CardType.LOCOMOTIVE) {
                    locomotiveCount++;
                }
            }

            // If there are 3 or more locomotive cards, return them to the deck and reshuffle
            // If there are fewer than 3 locomotive cards, set them as the face-up cards
            if (locomotiveCount < 3) {
                System.arraycopy(tempFaceUpCards, 0, faceUpCards, 0, MAX_FACE_UP_CARDS);
                break;
            } else {
                // Return the drawn cards back to the deck and reshuffle
                for (TrainCard card : tempFaceUpCards) {
                    trainCardDeck.discardCard(card);
                }
                trainCardDeck.shuffleDeck();
                locomotiveCount = 0; // Reset count for the next draw
            }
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
