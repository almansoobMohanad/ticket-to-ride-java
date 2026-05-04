package cards;

/**
 * Manages the five face-up train cards available to players.
 * Ensures the face-up pile is refilled and enforces locomotive replacement rules.
 */
public class FaceUpPile {

    private final int MAX_FACE_UP_CARDS = 5;
    private final TrainCardDeck trainCardDeck;
    private final TrainCard[] faceUpCards;

    /**
     * Constructs a face-up pile backed by the given train card deck.
     *
     * @param trainCardDeck the deck used to refill face-up cards
     */
    public FaceUpPile(TrainCardDeck trainCardDeck) {
        this.trainCardDeck = trainCardDeck;
        this.faceUpCards = new TrainCard[MAX_FACE_UP_CARDS];
        initializeFaceUpCards();
    }

    /**
     * Initializes the face-up cards, enforcing the locomotive replacement rule.
     */
    private void initializeFaceUpCards() {
        TrainCard[] tempFaceUpCards = new TrainCard[MAX_FACE_UP_CARDS];
        try {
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
        } catch (Exception e) {
            // Handle exceptions related to drawing cards (e.g., empty deck)
            System.err.println("Error initializing face-up cards: " + e.getMessage());
        }
    }

    /**
     * Determines whether the provided cards contain three or more locomotives.
     *
     * @param faceUpCards the current face-up cards to evaluate
     * @return true if three or more locomotives are present
     */
    private boolean hasThreeOrMoreLocomotives(TrainCard[] faceUpCards) {
        int locomotiveCount = 0;
        for (TrainCard card : faceUpCards) {
            if (card != null && card.getType().isLocomotive()) {
                locomotiveCount++;
            }
        }
        return locomotiveCount >= 3;
    }

    /**
     * Checks the current face-up cards and refills them if too many locomotives are present.
     */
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

    /**
     * Returns the face-up card at the specified index.
     *
     * @param index the index of the face-up card
     * @return the train card at the requested position
     * @throws IllegalArgumentException if the index is out of bounds
     */
    public TrainCard getFaceUpCard(int index) {
        if (index < 0 || index >= MAX_FACE_UP_CARDS) {
            throw new IllegalArgumentException("Invalid index for face-up cards.");
        }
        return faceUpCards[index];
    }

    /**
     * Returns the array of current face-up cards.
     *
     * @return the current face-up cards array
     */
    public TrainCard[] getFaceUpCards() {
        return faceUpCards;
    }

    /**
     * Draws a face-up card, refilling the empty slot and enforcing locomotive rules.
     *
     * @param index the index of the card to draw
     * @return the drawn train card
     * @throws IllegalArgumentException if the index is invalid
     */
    public TrainCard drawFaceUpCard(int index) {
        if (index < 0 || index >= MAX_FACE_UP_CARDS) {
            throw new IllegalArgumentException("Invalid index for face-up cards.");
        }
        try {
            TrainCard drawnCard = faceUpCards[index];
            faceUpCards[index] = null; // Mark the slot as empty
            refillFaceUpCard(index); // Refill the drawn card immediately
            locomotiveCheckAndRefill(); // Check for 3 or more locomotives and reshuffle if necessary
            return drawnCard;
        } catch (Exception e) {
            System.err.println("Error drawing face-up card: " + e.getMessage());
            return null; // Return null if an error occurs during drawing
        }
    }

    /**
     * Refills a single face-up card slot from the deck.
     *
     * @param index the index of the slot to refill
     * @throws IllegalArgumentException if the index is invalid
     */
    private void refillFaceUpCard(int index) throws Exception {
        if (index < 0 || index >= MAX_FACE_UP_CARDS) {
            throw new IllegalArgumentException("Invalid index for face-up cards.");
        }
        if (faceUpCards[index] == null) {
            faceUpCards[index] = trainCardDeck.drawCardFromDeck();
        }
    }
} 
