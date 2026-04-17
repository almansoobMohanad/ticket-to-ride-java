package actions;

import cards.TrainCardDeck;
import player.Player;

public class DrawTrainFaceDownAction extends Action {

    private final TrainCardDeck cardToDraw;
    private final Player playerToDrawCard;

    public DrawTrainFaceDownAction(TrainCardDeck cardToDraw, Player playerToDrawCard) {
        this.playerToDrawCard = playerToDrawCard;
        this.cardToDraw = cardToDraw;
    }


    @Override
    public void validate() throws Exception {
        // Implement validation logic for drawing a card
    }

    @Override
    public void execute() throws Exception {
        this.playerToDrawCard.addTrainCard(cardToDraw.drawCardFromDeck());
    }

    @Override
    public Player getPlayer() {
        // Return the player who is performing the action
        return null; // Placeholder, should return the actual player object
    }
}
