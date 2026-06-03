package actions;

import cards.TrainCard;
import cards.TrainCardDeck;
import player.Player;

/**
 * Action that draws one train card from the face-down deck into a player's hand.
 *
 * <p>The deck automatically reshuffles the discard pile when it runs low, so
 * {@link #validate()} performs no pre-check. {@link #execute()} still guards
 * against a truly empty deck (discard pile also exhausted) by throwing if
 * {@link cards.TrainCardDeck#drawCardFromDeck()} returns {@code null}.
 */
public class DrawTrainFaceDownAction extends Action {

    private final Player playerToDrawCard;
    private final TrainCardDeck trainCardDeck;

    /**
     * Constructs a draw-face-down action.
     *
     * @param playerToDrawCard the player who will receive the drawn card
     * @param trainCardDeck    the face-down deck to draw from
     */
    public DrawTrainFaceDownAction(Player playerToDrawCard, TrainCardDeck trainCardDeck) {
        this.playerToDrawCard = playerToDrawCard;
        this.trainCardDeck    = trainCardDeck;
    }

    /**
     * No precondition check required — the deck reshuffles the discard pile
     * automatically when empty.
     */
    @Override
    public void validate() throws Exception {
        // Deck auto-reshuffles the discard pile when empty, so no pre-check needed here.
    }

    /**
     * Draws the top card from the face-down deck and adds it to the player's hand.
     *
     * @throws Exception if the deck and discard pile are both exhausted
     */
    @Override
    public void execute() throws Exception {
        TrainCard card = trainCardDeck.drawCardFromDeck();
        if (card == null) throw new Exception("The deck is empty.");
        playerToDrawCard.addTrainCard(card);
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
        return "Player " + playerToDrawCard.getPlayerNo() + " drew a card from the deck.";
    }
}