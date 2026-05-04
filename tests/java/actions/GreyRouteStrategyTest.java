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

class GreyRouteStrategyTest {

    private Player player;
    private Route greyRoute;

    @BeforeEach
    void setUp() {
        player = new Player(1, PlayerColor.RED);
        greyRoute = new Route(new City("A", 0, 0), new City("B", 0, 0), RouteColour.GREY, 3);
    }

    @Test
    void selectCards_returnsChosenColourCards() throws Exception {
        player.addTrainCard(new TrainCard(CardType.BLUE));
        player.addTrainCard(new TrainCard(CardType.BLUE));
        player.addTrainCard(new TrainCard(CardType.BLUE));

        List<TrainCard> selected = new GreyRouteStrategy(CardType.BLUE).selectCards(player, greyRoute);

        assertEquals(3, selected.size());
        assertTrue(selected.stream().allMatch(c -> c.getType().equals(CardType.BLUE)));
    }

    @Test
    void selectCards_fillsRemainingWithLocomotives() throws Exception {
        player.addTrainCard(new TrainCard(CardType.BLUE));
        player.addTrainCard(new TrainCard(CardType.BLUE));
        player.addTrainCard(new TrainCard(CardType.LOCOMOTIVE));

        List<TrainCard> selected = new GreyRouteStrategy(CardType.BLUE).selectCards(player, greyRoute);

        assertEquals(3, selected.size());
        long blueCount = selected.stream().filter(c -> c.getType().equals(CardType.BLUE)).count();
        long locoCount = selected.stream().filter(c -> c.getType().isLocomotive()).count();
        assertEquals(2, blueCount);
        assertEquals(1, locoCount);
    }

    @Test
    void selectCards_throwsWhenInsufficientCards() {
        player.addTrainCard(new TrainCard(CardType.BLUE));
        // Only 1 BLUE card for distance-3 route
        assertThrows(Exception.class, () -> new GreyRouteStrategy(CardType.BLUE).selectCards(player, greyRoute));
    }

    @Test
    void affordableColours_returnsColoursThatPlayerCanAfford() {
        // 3 BLUE cards — can afford BLUE for distance 3
        player.addTrainCard(new TrainCard(CardType.BLUE));
        player.addTrainCard(new TrainCard(CardType.BLUE));
        player.addTrainCard(new TrainCard(CardType.BLUE));

        List<CardType> affordable = GreyRouteStrategy.affordableColours(player, 3);

        assertTrue(affordable.contains(CardType.BLUE));
    }

    @Test
    void affordableColours_countsLocomotivesAsWilds() {
        // 2 BLUE + 1 locomotive — still affords distance 3
        player.addTrainCard(new TrainCard(CardType.BLUE));
        player.addTrainCard(new TrainCard(CardType.BLUE));
        player.addTrainCard(new TrainCard(CardType.LOCOMOTIVE));

        List<CardType> affordable = GreyRouteStrategy.affordableColours(player, 3);

        assertTrue(affordable.contains(CardType.BLUE));
    }

    @Test
    void affordableColours_excludesInsufficientColours() {
        // Only 1 BLUE card — cannot afford distance 3
        player.addTrainCard(new TrainCard(CardType.BLUE));

        List<CardType> affordable = GreyRouteStrategy.affordableColours(player, 3);

        assertFalse(affordable.contains(CardType.BLUE));
    }

    @Test
    void affordableColours_returnsEmptyWhenNoCardsInHand() {
        List<CardType> affordable = GreyRouteStrategy.affordableColours(player, 3);
        assertTrue(affordable.isEmpty());
    }
}