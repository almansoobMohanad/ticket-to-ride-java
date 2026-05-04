package actions;

import player.Player;
import cards.TrainCard;
import map.Route;

import java.util.ArrayList;
import java.util.List;

/**
 * {@link CardSelectionStrategy} for routes with a specific colour requirement.
 *
 * <p>Selection priority: matching-colour cards are taken first, then any
 * remaining slots are filled with locomotive (wild) cards from the player's hand.
 * Throws if the combined count is insufficient for the route's length.
 */
public class ColourRouteStrategy implements CardSelectionStrategy {

    /**
     * Selects cards to satisfy a coloured route's cost.
     *
     * <p>Matching-colour cards are collected first; locomotive cards fill any
     * remaining slots. The route colour is read from {@code route.getColour()}.
     *
     * @param player the player whose hand is inspected
     * @param route  the coloured route being claimed
     * @return the list of cards to spend, sized exactly {@code route.getDistance()}
     * @throws Exception if the player does not hold enough matching and/or
     *                   locomotive cards to cover the full route length
     */
    @Override
    public List<TrainCard> selectCards(Player player, Route route) throws Exception {
        int remaining = route.getDistance();
        List<TrainCard> selected = new ArrayList<>();

        for (TrainCard card : player.getTrainCards()) {
            if (remaining == 0) break;
            if (card.getType().getName().equals(route.getColour().getName())) {
                selected.add(card);
                remaining--;
            }
        }

        // Fill remaining with locomotives
        for (TrainCard card : player.getTrainCards()) {
            if (remaining == 0) break;
            if (card.getType().isLocomotive() && !selected.contains(card)) {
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
