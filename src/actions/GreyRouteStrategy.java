package actions;

import player.Player;
import cards.CardType;
import cards.TrainCard;
import map.Route;

import java.util.ArrayList;
import java.util.List;

/**
 * {@link CardSelectionStrategy} for grey (wild-colour) routes.
 *
 * <p>Grey routes accept any single non-locomotive colour chosen by the player.
 * The chosen colour is supplied at construction time. Selection priority mirrors
 * {@link ColourRouteStrategy}: chosen-colour cards first, then locomotives to
 * fill any remaining slots.
 *
 * <p>Use {@link #affordableColours(Player, int)} before constructing an instance
 * to present the player with only the colours they can actually afford.
 */
public class GreyRouteStrategy implements CardSelectionStrategy {

    private final CardType chosenColour;

    /**
     * Constructs a strategy for a grey route using the specified colour.
     *
     * @param chosenColour the non-locomotive colour the player has selected to spend
     */
    public GreyRouteStrategy(CardType chosenColour) {
        this.chosenColour = chosenColour;
    }

    /**
     * Returns the non-locomotive colours the player can afford for a grey route of
     * the given length, accounting for locomotives as wild-card supplements.
     *
     * <p>A colour qualifies when {@code count(colour) + count(locomotives) >= distance}.
     *
     * @param player   the player whose hand is examined
     * @param distance the length of the grey route being considered
     * @return a list of affordable {@link CardType}s; empty if none qualify
     */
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

    /**
     * Selects cards to satisfy a grey route's cost using the pre-chosen colour.
     *
     * <p>Cards of the chosen colour are collected first; locomotive cards fill any
     * remaining slots.
     *
     * @param player the player whose hand is inspected
     * @param route  the grey route being claimed
     * @return the list of cards to spend, sized exactly {@code route.getDistance()}
     * @throws Exception if the player does not hold enough cards of the chosen colour
     *                   and/or locomotives to cover the full route length
     */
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
