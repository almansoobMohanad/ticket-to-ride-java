package actions;

import Player.Player;
import cards.CardType;
import cards.TrainCard;
import map.Route;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete Strategy — grey routes.
 * Uses the colour chosen by the user, then fills with locomotives.
 */
public class GreyRouteStrategy implements CardSelectionStrategy {

    private final CardType chosenColour;

    public GreyRouteStrategy(CardType chosenColour) {
        this.chosenColour = chosenColour;
    }

    @Override
    public List<TrainCard> selectCards(Player player, Route route) throws Exception {
        int remaining = route.getDistance();
        List<TrainCard> selected = new ArrayList<>();

        // Spend chosen colour cards first
        for (TrainCard card : player.getTrainCards()) {
            if (remaining == 0) break;
            if (card.getCardType() == chosenColour) {
                selected.add(card);
                remaining--;
            }
        }

        // Fill remaining with locomotives
        for (TrainCard card : player.getTrainCards()) {
            if (remaining == 0) break;
            if (card.getCardType() == CardType.LOCOMOTIVE && !selected.contains(card)) {
                selected.add(card);
                remaining--;
            }
        }

        if (remaining > 0) {
            throw new Exception("Not enough " + chosenColour + " cards to claim this grey route.");
        }

        return selected;
    }
}
