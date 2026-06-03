package actions;

import cards.TrainCard;
import cards.TrainCardDeck;
import map.Route;
import player.Player;

import java.util.List;

/**
 * Action that allows a player to claim a route on the board by spending train cards.
 *
 * <p>Uses a {@link CardSelectionStrategy} to determine which cards from the player's
 * hand satisfy the route's colour and length requirements. On execution, the selected
 * cards are removed from the player's hand and discarded to the deck, the player's
 * train car pieces are decremented, the route is marked as claimed, and the player's
 * score is updated via {@link Scoring#scoreForRoute(int)}.
 *
 * <p>The strategy can be swapped at any point before execution via
 * {@link #setStrategy(CardSelectionStrategy)}, supporting routes that accept
 * multiple valid card combinations (e.g. grey routes).
 */
public class ClaimRoute extends Action {

    private final Player player;
    private final Route route;
    private final TrainCardDeck trainCardDeck;
    private CardSelectionStrategy strategy;

    /**
     * Constructs a {@code ClaimRoute} action.
     *
     * @param player        the player attempting to claim the route
     * @param route         the route to be claimed
     * @param strategy      the card-selection strategy used to satisfy the route cost
     * @param trainCardDeck the deck to which discarded cards are returned;
     *                      may be {@code null} in test contexts
     */
    public ClaimRoute(Player player, Route route, CardSelectionStrategy strategy, TrainCardDeck trainCardDeck) {
        this.player        = player;
        this.route         = route;
        this.strategy      = strategy;
        this.trainCardDeck = trainCardDeck;
    }

    /**
     * Replaces the card-selection strategy used when this action is validated or executed.
     *
     * @param strategy the new strategy to apply; must not be {@code null}
     */
    public void setStrategy(CardSelectionStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Validates that the route has not already been claimed and that the player holds
     * cards satisfying the route cost under the current strategy.
     *
     * @throws Exception if the route is already claimed, or if the player lacks
     *                   the required cards as determined by the strategy
     */
    @Override
    public void validate() throws Exception {
        if (route.isClaimed())
            throw new Exception("Route is already claimed.");
        strategy.selectCards(player, route);
    }

    /**
     * Claims the route: removes the required cards from the player's hand, discards
     * them to the deck, decrements the player's train car pieces, marks the route as
     * owned by the player, and awards the corresponding score.
     *
     * @throws Exception if card selection fails (propagated from the strategy)
     */
    @Override
    public void execute() throws Exception {
        List<TrainCard> toRemove = strategy.selectCards(player, route);
        for (TrainCard card : toRemove) {
            player.removeTrainCard(card);
            if (trainCardDeck != null) {
                trainCardDeck.discardCard(card);
            }
        }

        player.updateTrainCarPieces(route.getDistance());
        route.claim(player);
        player.updateScore(Scoring.scoreForRoute(route.getDistance()));
    }

    /**
     * Returns the player associated with this action.
     *
     * @return the acting player; never {@code null}
     */
    @Override
    public Player getPlayer() {
        return player;
    }

    @Override
    public String getDescription() {
        return "Player " + player.getPlayerNo() + " claimed "
                + route.getCityA().getName() + " → " + route.getCityB().getName()
                + " for " + Scoring.scoreForRoute(route.getDistance()) + " pts.";
    }
}
