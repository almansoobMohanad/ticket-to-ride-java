package Action;

import Cards.TrainCardDeck;
import Player.Player;

public class DrawTrainCard extends Action{

    private Player playerToDrawCard;
    private TrainCardDeck trainCardDeck;
    private int indexOfCardToDraw;

    public DrawTrainCard(Player player, TrainCardDeck trainCardDeck, int indexOfCardToDraw) {
        this.playerToDrawCard = player;
        this.trainCardDeck = trainCardDeck;
        this.indexOfCardToDraw = indexOfCardToDraw;
    }

    @Override
    public void validate() {
        // validate that the face-up cards are available for drawing
        if (trainCardDeck.getFaceUpCards().isEmpty()) {
            throw new IllegalStateException("No face-up cards available to draw.");
        }
    }

    @Override
    public void execute() throws Exception {
        // Draw a card from the face-up cards
        playerToDrawCard.addTrainCard(trainCardDeck.drawCardFromDeck());
    }

    @Override
    public Player getPlayer() {
        return this.playerToDrawCard;
    }
}
