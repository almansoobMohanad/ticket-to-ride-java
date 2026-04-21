package actions;

import cards.TrainCard;
import cards.TrainCardDeck;
import map.Route;
import Player.Player;

import java.util.List;

/**
 * Holds a reference to a CardSelectionStrategy
 */
public class ClaimRoute extends Action {

    private static final int[] SCORE_TABLE = {0, 1, 2, 4, 7, 10, 15};

    private final Player player;
    private final Route route;
    private final TrainCardDeck trainCardDeck;
    private CardSelectionStrategy strategy;

    public ClaimRoute(Player player, Route route, CardSelectionStrategy strategy, TrainCardDeck trainCardDeck) {
        this.player        = player;
        this.route         = route;
        this.strategy      = strategy;
        this.trainCardDeck = trainCardDeck;
    }

    // To switch strategy during game
    public void setStrategy(CardSelectionStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public void validate() throws Exception {
        if (route.isClaimed()) {
            throw new Exception("Route is already claimed.");
        }

        strategy.selectCards(player, route);
    }

    @Override
    public void execute() throws Exception {
        if (route.isClaimed()) {
            throw new Exception("Route is already claimed.");
        }

        // Strategy selects and validates cards
        List<TrainCard> toRemove = strategy.selectCards(player, route);
        for (TrainCard card : toRemove) {
            player.removeTrainCard(card);
            if (trainCardDeck != null) {
                trainCardDeck.discardCard(card);
            }
        }

        player.updateTrainCarPieces(route.getDistance());
        route.claim(player);
        player.updateScore(SCORE_TABLE[route.getDistance()]);
    }

    @Override
    public Player getPlayer() {
        return player;
    }
}
