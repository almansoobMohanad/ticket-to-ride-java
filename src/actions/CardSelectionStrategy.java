package actions;

import Player.Player;
import cards.TrainCard;
import map.Route;

import java.util.List;

/**
 * Strategy interface for claiming a route.
 */
public interface CardSelectionStrategy {
    List<TrainCard> selectCards(Player player, Route route) throws Exception;
}
