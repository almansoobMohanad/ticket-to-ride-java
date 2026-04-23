package actions;

import player.Player;
import cards.CardType;
import cards.TrainCard;
import map.Route;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete Strategy — colour routes.
 * Spends matching colour cards first, then fills with locomotives.
 */
public class ColourRouteStrategy implements CardSelectionStrategy {

    @Override
    public List<TrainCard> selectCards(Player player, Route route) throws Exception {
        int remaining = route.getDistance();
        List<TrainCard> selected = new ArrayList<>();

        for (TrainCard card : player.getTrainCards()) {
            if (remaining == 0) break;
            if (card.getType().name().equals(route.getColour().name())) {
                selected.add(card);
                remaining--;
            }
        }

        // Fill remaining with locomotives
        for (TrainCard card : player.getTrainCards()) {
            if (remaining == 0) break;
            if (card.getType() == CardType.LOCOMOTIVE && !selected.contains(card)) {
                selected.add(card);
                remaining--;
            }
        }

        if (remaining > 0) {
            throw new Exception("Player does not have enough matching cards to claim this route.");
        }

        return selected;
    }
}
