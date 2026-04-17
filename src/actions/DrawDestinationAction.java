package actions;

import Cards.Card;
import Cards.DestinationDeck;
import Player.Player;

public class DrawDestinationAction extends Action.Action {

    private final Player playerToDrawCard;
    private final DestinationDeck destinationDeck;

    public DrawDestinationAction(
            Player playerToDrawCard,
            DestinationDeck destinationDeck
    ) {
        this.playerToDrawCard = playerToDrawCard;
        this.destinationDeck = destinationDeck;
    }

    @Override
    public void validate() throws Exception {

    }

    @Override
    public void execute() throws Exception {
        Card drawnCard = destinationDeck.drawCardFromDeck();
        playerToDrawCard.addDestinationCard(drawnCard);
    }

    @Override
    public Player getPlayer() {
        return null;
    }
}
