package actions;

import cards.DestinationCard;
import cards.DestinationDeck;
import player.Player;

/**
 * Action that draws one destination ticket from the destination deck into a player's hand.
 *
 * <p>Destination cards commit the player to connecting two cities by the end of the
 * game; completed tickets award points while incomplete ones incur a penalty.
 * No preconditions are checked beyond the deck providing a card — the deck's
 * own shuffle logic handles the empty-deck case.
 */
public class DrawDestinationAction extends Action {

    private final Player playerToDrawCard;
    private final DestinationDeck destinationDeck;

    /**
     * Constructs a draw-destination action.
     *
     * @param playerToDrawCard the player who will receive the destination card
     * @param destinationDeck  the deck to draw from
     */
    public DrawDestinationAction(
            Player playerToDrawCard,
            DestinationDeck destinationDeck
    ) {
        this.playerToDrawCard = playerToDrawCard;
        this.destinationDeck = destinationDeck;
    }

    /**
     * No precondition check required for this action.
     */
    @Override
    public void validate() throws Exception {
    }

    /**
     * Draws the top destination card from the deck and adds it to the player's hand.
     *
     * @throws Exception if the destination deck is empty
     */
    @Override
    public void execute() throws Exception {
        DestinationCard drawnCard = destinationDeck.drawCardFromDeck();
        playerToDrawCard.addDestCard(drawnCard);
    }

    /**
     * Returns the destination card most recently added to the player's hand by this action.
     *
     * <p>Must only be called after {@link #execute()}; the result is undefined otherwise.
     *
     * @return the drawn destination card
     */
    public DestinationCard getDrawnCard() {
        return playerToDrawCard.getDestCards().get(playerToDrawCard.getDestCards().size() - 1);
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
        return "Player " + playerToDrawCard.getPlayerNo() + " drew a destination ticket.";
    }
}
