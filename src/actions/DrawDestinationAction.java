package actions;

import cards.DestinationCard;
import cards.DestinationDeck;
import player.Player;

public class DrawDestinationAction extends Action {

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
        DestinationCard drawnCard = destinationDeck.drawCardFromDeck();
        playerToDrawCard.addDestCard(drawnCard);
    }

    public DestinationCard getDrawnCard() {
        return playerToDrawCard.getDestCards().get(playerToDrawCard.getDestCards().size() - 1);
    }

    @Override
    public Player getPlayer() {
        return playerToDrawCard;
    }
}
