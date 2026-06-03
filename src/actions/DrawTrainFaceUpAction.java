package actions;

import cards.FaceUpPile;
import cards.TrainCard;
import player.Player;

/**
 * Action that draws one train card from the face-up pile into a player's hand.
 *
 * <p>The game rules forbid drawing a locomotive as the second card in a turn.
 * This constraint is enforced in both {@link #validate()} and {@link #execute()}.
 * The target card is resolved at construction time so that {@link #wasLocomotive()}
 * can be queried by the game engine before the draw is committed.
 */
public class DrawTrainFaceUpAction extends Action {

    private final Player playerToDrawCard;
    private final int indexOfCardToDraw;
    private final FaceUpPile faceUpPile;
    private final boolean isSecondDraw;
    private final TrainCard drawnCard;

    /**
     * Constructs a draw-face-up action, resolving the target card immediately.
     *
     * @param playerToDrawCard the player who will receive the drawn card
     * @param faceUpPile       the face-up pile to draw from
     * @param indexOfCardToDraw zero-based index of the card to draw from the face-up pile
     * @param isSecondDraw     {@code true} if this is the player's second draw in a turn;
     *                         locomotive cards are forbidden as a second draw
     */
    public DrawTrainFaceUpAction(
            Player playerToDrawCard,
            FaceUpPile faceUpPile,
            int indexOfCardToDraw,
            boolean isSecondDraw
    ) {
        this.playerToDrawCard   = playerToDrawCard;
        this.indexOfCardToDraw  = indexOfCardToDraw;
        this.faceUpPile         = faceUpPile;
        this.isSecondDraw       = isSecondDraw;
        this.drawnCard          = getTargetCard();
    }

    /**
     * Validates that the targeted slot is occupied and, if this is the second draw
     * of the turn, that the card is not a locomotive.
     *
     * @throws Exception if the slot is empty, or if a locomotive is drawn as the
     *                   second card of the turn
     */
    @Override
    public void validate() throws Exception {
        if (drawnCard == null)
            throw new Exception("No card available at that slot.");
        if (isSecondDraw && drawnCard.getType().isLocomotive())
            throw new Exception("Cannot draw a face-up locomotive as your second card.");
    }

    /**
     * Validates and draws the targeted face-up card, adding it to the player's hand.
     * The card's slot in the face-up pile is then refilled from the deck.
     *
     * @throws Exception if validation fails (slot empty or illegal locomotive draw)
     */
    @Override
    public void execute() throws Exception {
        try {
            validate();
            this.playerToDrawCard.addTrainCard(faceUpPile.drawFaceUpCard(indexOfCardToDraw));
        } catch (Exception e) {
            throw new Exception("Invalid action: " + e.getMessage());
        }
    }

    /**
     * Returns whether the targeted card was a locomotive.
     *
     * <p>Used by the game engine to end the drawing phase early — a locomotive
     * counts as both draws in a turn.
     *
     * @return {@code true} if the target card is a locomotive; {@code false} otherwise
     *         or if the slot was empty
     */
    public boolean wasLocomotive() {
        return drawnCard != null && drawnCard.getType().isLocomotive();
    }

    /**
     * Returns the player associated with this action.
     *
     * @return the acting player; never {@code null}
     */
    @Override
    public Player getPlayer() {
        return playerToDrawCard;
    }

    @Override
    public String getDescription() {
        String cardName = drawnCard != null ? drawnCard.getType().getName() : "unknown";
        return "Player " + playerToDrawCard.getPlayerNo() + " drew a " + cardName + " card from the face-up pile.";
    }

    private TrainCard getTargetCard() {
        var faceUp = faceUpPile.getFaceUpCards();
        if (indexOfCardToDraw < 0 || indexOfCardToDraw >= faceUp.length) return null;
        return faceUpPile.getFaceUpCard(indexOfCardToDraw);
    }
}
