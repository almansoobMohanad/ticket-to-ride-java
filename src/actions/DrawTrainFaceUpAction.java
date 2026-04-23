package actions;

import cards.FaceUpPile;
import cards.CardType;
import cards.TrainCard;
import cards.TrainCardDeck;
import player.Player;

public class DrawTrainFaceUpAction extends Action {

    private final Player playerToDrawCard;
    private final int indexOfCardToDraw;
    private final FaceUpPile faceUpPile;
    private final TrainCardDeck trainCardDeck;
    private final int indexOfCardToDraw;
    private final boolean isSecondDraw;

    public DrawTrainFaceUpAction(
            Player playerToDrawCard,
            int indexOfCardToDraw,
            FaceUpPile faceUpPile
    ) {
        this.playerToDrawCard = playerToDrawCard;
    private TrainCard drawnCard;

    public DrawTrainFaceUpAction(Player playerToDrawCard, TrainCardDeck trainCardDeck,
                                 int indexOfCardToDraw, boolean isSecondDraw) {
        this.playerToDrawCard  = playerToDrawCard;
        this.trainCardDeck     = trainCardDeck;
        this.indexOfCardToDraw = indexOfCardToDraw;
        this.faceUpPile = faceUpPile;
        this.isSecondDraw      = isSecondDraw;
    }

    @Override
    public void validate() throws Exception {
        TrainCard card = getTargetCard();
        if (card == null)
            throw new Exception("No card available at that slot.");
        if (isSecondDraw && card.getCardType() == CardType.LOCOMOTIVE)
            throw new Exception("Cannot draw a face-up locomotive as your second card.");
    }

    @Override
    public void execute() throws Exception {
        this.playerToDrawCard.addTrainCard(faceUpPile.drawFaceUpCard(indexOfCardToDraw));
        drawnCard = trainCardDeck.drawFaceUpCard(indexOfCardToDraw);
        trainCardDeck.refillFaceUpCard();
        playerToDrawCard.addTrainCard(drawnCard);
    }

    /** True if the card drawn was a locomotive — used by GameEngine to end the turn early. */
    public boolean wasLocomotive() {
        return drawnCard != null && drawnCard.getCardType() == CardType.LOCOMOTIVE;
    }

    @Override
    public Player getPlayer() {
        return playerToDrawCard;
    }

    private TrainCard getTargetCard() {
        var faceUp = trainCardDeck.getFaceUpCards();
        if (indexOfCardToDraw < 0 || indexOfCardToDraw >= faceUp.size()) return null;
        return faceUp.get(indexOfCardToDraw);
    }
}
