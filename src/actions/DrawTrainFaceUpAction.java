package actions;

import cards.FaceUpPile;
import player.Player;

public class DrawTrainFaceUpAction extends Action {

    private final Player playerToDrawCard;
    private final int indexOfCardToDraw;
    private final FaceUpPile faceUpPile;

    public DrawTrainFaceUpAction(
            Player playerToDrawCard,
            int indexOfCardToDraw,
            FaceUpPile faceUpPile
    ) {
        this.playerToDrawCard = playerToDrawCard;
        this.indexOfCardToDraw = indexOfCardToDraw;
        this.faceUpPile = faceUpPile;
    }

    @Override
    public void validate() throws Exception {
        // Implement validation logic for drawing a card
    }

    @Override
    public void execute() throws Exception {
        this.playerToDrawCard.addTrainCard(faceUpPile.drawFaceUpCard(indexOfCardToDraw));
    }

    @Override
    public Player getPlayer() {
        // Return the player who is performing the action
        return null; // Placeholder, should return the actual player object
    }
}
