package actions;

import player.Player;
import cards.TrainCard;
import map.Route;

import java.util.List;

/**
 * Strategy for selecting train cards from a player's hand to satisfy a route's cost.
 *
 * <p>Concrete implementations encode the colour rules for different route types
 * (e.g. {@link ColourRouteStrategy} for coloured routes, {@link GreyRouteStrategy}
 * for grey routes). The strategy is also used by {@link ClaimRoute#validate()} to
 * check affordability without committing to the action.
 */
public interface CardSelectionStrategy {

    /**
     * Selects the exact train cards from {@code player}'s hand that should be
     * spent to claim {@code route}.
     *
     * <p>Implementations must not modify the player's hand — card removal is
     * performed by {@link ClaimRoute#execute()}.
     *
     * @param player the player whose hand is inspected
     * @param route  the route being claimed
     * @return an unmodifiable-safe list of cards to be discarded; never {@code null}
     * @throws Exception if the player cannot afford the route under this strategy
     */
    List<TrainCard> selectCards(Player player, Route route) throws Exception;
}
