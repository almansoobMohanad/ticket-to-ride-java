package actions;

import cards.FaceUpPile;
import cards.TrainCard;
import player.Player;

public class DrawTrainFaceUpAction extends Action {

    private final Player playerToDrawCard;
    private final int indexOfCardToDraw;
    private final FaceUpPile faceUpPile;
    private final boolean isSecondDraw;
    private final TrainCard drawnCard;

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

    @Override
    public void validate() throws Exception {
        if (drawnCard == null)
            throw new Exception("No card available at that slot.");
        if (isSecondDraw && drawnCard.getType().isLocomotive())
            throw new Exception("Cannot draw a face-up locomotive as your second card.");
    }

    @Override
    public void execute() throws Exception {
        try {
            validate();
            this.playerToDrawCard.addTrainCard(faceUpPile.drawFaceUpCard(indexOfCardToDraw));
        } catch (Exception e) {
            throw new Exception("Invalid action: " + e.getMessage());
        }
    }

    /** True if the card drawn was a locomotive — used by GameEngine to end the turn early. */
    public boolean wasLocomotive() {
        return drawnCard != null && drawnCard.getType().isLocomotive();
    }

    @Override
    public Player getPlayer() {
        return playerToDrawCard;
    }

    private TrainCard getTargetCard() {
        var faceUp = faceUpPile.getFaceUpCards();
        if (indexOfCardToDraw < 0 || indexOfCardToDraw >= faceUp.length) return null;
        return faceUpPile.getFaceUpCard(indexOfCardToDraw);
    }
}
