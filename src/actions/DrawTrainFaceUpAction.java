package actions;

import cards.TrainCardDeck;
import Player.Player;

public class DrawTrainFaceUpAction extends Action {

    private final Player playerToDrawCard;
    private final int indexOfCardToDraw;
    private final TrainCardDeck trainCardDeck;

    public DrawTrainFaceUpAction(
            Player playerToDrawCard,
            TrainCardDeck trainCardDeck,
            int indexOfCardToDraw
    ) {
        this.playerToDrawCard = playerToDrawCard;
        this.trainCardDeck = trainCardDeck;
        this.indexOfCardToDraw = indexOfCardToDraw;
    }

    @Override
    public void validate() throws Exception {
        // Implement validation logic for drawing a card
    }

    @Override
    public void execute() throws Exception {
        this.playerToDrawCard.addTrainCard(trainCardDeck.drawFaceUpCard(indexOfCardToDraw));
    }

    @Override
    public Player getPlayer() {
        // Return the player who is performing the action
        return null; // Placeholder, should return the actual player object
    }
}
