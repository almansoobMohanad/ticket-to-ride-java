package actions;

import cards.TrainCard;
import cards.TrainCardDeck;
import player.Player;

public class DrawTrainFaceDownAction extends Action {

    private final Player playerToDrawCard;
    private final TrainCardDeck trainCardDeck;

    public DrawTrainFaceDownAction(Player playerToDrawCard, TrainCardDeck trainCardDeck) {
        this.playerToDrawCard = playerToDrawCard;
        this.trainCardDeck    = trainCardDeck;
    }

    @Override
    public void validate() throws Exception {
        // Deck auto-reshuffles the discard pile when empty, so no pre-check needed here.
    }

    @Override
    public void execute() throws Exception {
        TrainCard card = trainCardDeck.drawCardFromDeck();
        if (card == null) throw new Exception("The deck is empty.");
        playerToDrawCard.addTrainCard(card);
    }

    @Override
    public Player getPlayer() {
        return playerToDrawCard;
    }
}