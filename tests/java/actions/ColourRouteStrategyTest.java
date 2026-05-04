package actions;

import cards.CardType;
import cards.TrainCard;
import map.City;
import map.Route;
import map.RouteColour;
import player.Player;
import player.PlayerColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ColourRouteStrategyTest {

    private Player player;
    private Route orangeRoute;
    private ColourRouteStrategy strategy;

    @BeforeEach
    void setUp() {
        player = new Player(1, PlayerColor.BLUE);
        orangeRoute = new Route(new City("A", 0, 0), new City("B", 0, 0), RouteColour.ORANGE, 3);
        strategy = new ColourRouteStrategy();
    }

    @Test
    void selectCards_returnsExactMatchingColourCards() throws Exception {
        player.addTrainCard(new TrainCard(CardType.ORANGE));
        player.addTrainCard(new TrainCard(CardType.ORANGE));
        player.addTrainCard(new TrainCard(CardType.ORANGE));

        List<TrainCard> selected = strategy.selectCards(player, orangeRoute);

        assertEquals(3, selected.size());
        assertTrue(selected.stream().allMatch(c -> c.getType().equals(CardType.ORANGE)));
    }

    @Test
    void selectCards_fillsRemainingWithLocomotives() throws Exception {
        player.addTrainCard(new TrainCard(CardType.ORANGE));
        player.addTrainCard(new TrainCard(CardType.ORANGE));
        player.addTrainCard(new TrainCard(CardType.LOCOMOTIVE));

        List<TrainCard> selected = strategy.selectCards(player, orangeRoute);

        assertEquals(3, selected.size());
        long orangeCount = selected.stream().filter(c -> c.getType().equals(CardType.ORANGE)).count();
        long locoCount   = selected.stream().filter(c -> c.getType().isLocomotive()).count();
        assertEquals(2, orangeCount);
        assertEquals(1, locoCount);
    }

    @Test
    void selectCards_throwsWhenInsufficientCards() {
        player.addTrainCard(new TrainCard(CardType.ORANGE));
        // Only 1 ORANGE card for a distance-3 route
        assertThrows(Exception.class, () -> strategy.selectCards(player, orangeRoute));
    }

    @Test
    void selectCards_throwsWhenNoMatchingColour() {
        player.addTrainCard(new TrainCard(CardType.BLUE));
        player.addTrainCard(new TrainCard(CardType.BLUE));
        player.addTrainCard(new TrainCard(CardType.BLUE));
        // No ORANGE cards, no locomotives
        assertThrows(Exception.class, () -> strategy.selectCards(player, orangeRoute));
    }

    @Test
    void selectCards_returnsCorrectCountForDistance1Route() throws Exception {
        Route shortRoute = new Route(new City("A", 0, 0), new City("B", 0, 0), RouteColour.ORANGE, 1);
        player.addTrainCard(new TrainCard(CardType.ORANGE));

        List<TrainCard> selected = strategy.selectCards(player, shortRoute);
        assertEquals(1, selected.size());
    }
}