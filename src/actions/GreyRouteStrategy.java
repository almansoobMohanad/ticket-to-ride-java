package actions;

import player.Player;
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

    /** Returns colours the player can afford to use on a grey route of the given distance. */
    public static List<CardType> affordableColours(Player player, int distance) {
        long locomotives = player.getTrainCards().stream()
                .filter(c -> c.getType().isLocomotive()).count();
        return player.getTrainCards().stream()
                .map(TrainCard::getType)
                .filter(c -> !c.isLocomotive())
                .collect(java.util.stream.Collectors.groupingBy(c -> c, java.util.stream.Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() + locomotives >= distance)
                .map(java.util.Map.Entry::getKey)
                .toList();
    }

    @Override
    public List<TrainCard> selectCards(Player player, Route route) throws Exception {
        int remaining = route.getDistance();
        List<TrainCard> selected = new ArrayList<>();

        // Spend chosen colour cards first
        for (TrainCard card : player.getTrainCards()) {
            if (remaining == 0) break;
            if (chosenColour.equals(card.getType())) {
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
            throw new Exception("Not enough " + chosenColour + " cards to claim this grey route.");
        }

        return selected;
    }
}
