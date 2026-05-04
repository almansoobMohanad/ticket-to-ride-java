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
    private Route redRoute;
    private ColourRouteStrategy strategy;

    @BeforeEach
    void setUp() {
        player = new Player(1, PlayerColor.RED);
        redRoute = new Route(new City("A", 0, 0), new City("B", 0, 0), RouteColour.RED, 3);
        strategy = new ColourRouteStrategy();
    }

    @Test
    void selectCards_returnsExactMatchingColourCards() throws Exception {
        player.addTrainCard(new TrainCard(CardType.RED));
        player.addTrainCard(new TrainCard(CardType.RED));
        player.addTrainCard(new TrainCard(CardType.RED));

        List<TrainCard> selected = strategy.selectCards(player, redRoute);

        assertEquals(3, selected.size());
        assertTrue(selected.stream().allMatch(c -> c.getType().equals(CardType.RED)));
    }

    @Test
    void selectCards_fillsRemainingWithLocomotives() throws Exception {
        player.addTrainCard(new TrainCard(CardType.RED));
        player.addTrainCard(new TrainCard(CardType.RED));
        player.addTrainCard(new TrainCard(CardType.LOCOMOTIVE));

        List<TrainCard> selected = strategy.selectCards(player, redRoute);

        assertEquals(3, selected.size());
        long redCount  = selected.stream().filter(c -> c.getType().equals(CardType.RED)).count();
        long locoCount = selected.stream().filter(c -> c.getType().isLocomotive()).count();
        assertEquals(2, redCount);
        assertEquals(1, locoCount);
    }

    @Test
    void selectCards_throwsWhenInsufficientCards() {
        player.addTrainCard(new TrainCard(CardType.RED));
        // Only 1 RED card for a distance-3 route
        assertThrows(Exception.class, () -> strategy.selectCards(player, redRoute));
    }

    @Test
    void selectCards_throwsWhenNoMatchingColour() {
        player.addTrainCard(new TrainCard(CardType.BLUE));
        player.addTrainCard(new TrainCard(CardType.BLUE));
        player.addTrainCard(new TrainCard(CardType.BLUE));
        // No RED cards, no locomotives
        assertThrows(Exception.class, () -> strategy.selectCards(player, redRoute));
    }

    @Test
    void selectCards_returnsCorrectCountForDistance1Route() throws Exception {
        Route shortRoute = new Route(new City("A", 0, 0), new City("B", 0, 0), RouteColour.RED, 1);
        player.addTrainCard(new TrainCard(CardType.RED));

        List<TrainCard> selected = strategy.selectCards(player, shortRoute);
        assertEquals(1, selected.size());
    }
}