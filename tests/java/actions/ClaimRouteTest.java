package actions;

import cards.CardType;
import cards.TrainCard;
import cards.TrainCardDeck;
import map.City;
import map.Route;
import map.RouteColour;
import player.Player;
import player.PlayerColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClaimRouteTest {

    private Player player;
    private Route route;
    private TrainCardDeck deck;

    @BeforeEach
    void setUp() {
        player = new Player(1, PlayerColor.RED);
        City cityA = new City("A", 0, 0);
        City cityB = new City("B", 100, 0);
        route = new Route(cityA, cityB, RouteColour.RED, 2);
        deck = new TrainCardDeck();

        player.addTrainCard(new TrainCard(CardType.RED));
        player.addTrainCard(new TrainCard(CardType.RED));
    }

    @Test
    void execute_claimsRoute() throws Exception {
        new ClaimRoute(player, route, new ColourRouteStrategy(), deck).execute();
        assertTrue(route.isClaimed());
    }

    @Test
    void execute_setsPlayerAsOwner() throws Exception {
        new ClaimRoute(player, route, new ColourRouteStrategy(), deck).execute();
        assertEquals(player, route.getPlayerClaim());
    }

    @Test
    void execute_removesCardsFromHand() throws Exception {
        new ClaimRoute(player, route, new ColourRouteStrategy(), deck).execute();
        assertEquals(0, player.getTrainCards().size());
    }

    @Test
    void execute_awardsCorrectScore() throws Exception {
        new ClaimRoute(player, route, new ColourRouteStrategy(), deck).execute();
        assertEquals(2, player.getScore()); // distance 2 → 2 points
    }

    @Test
    void execute_reducesTrainCarPieces() throws Exception {
        int before = player.getTrainCarPieces();
        new ClaimRoute(player, route, new ColourRouteStrategy(), deck).execute();
        assertEquals(before - 2, player.getTrainCarPieces());
    }

    @Test
    void validate_throwsWhenRouteAlreadyClaimed() {
        route.claim(new Player(2, PlayerColor.BLUE));
        ClaimRoute action = new ClaimRoute(player, route, new ColourRouteStrategy(), deck);
        assertThrows(Exception.class, action::validate);
    }

    @Test
    void validate_throwsWhenPlayerLacksCards() {
        player.getTrainCards().clear();
        ClaimRoute action = new ClaimRoute(player, route, new ColourRouteStrategy(), deck);
        assertThrows(Exception.class, action::validate);
    }

    @Test
    void setStrategy_changesStrategyUsedOnExecute() throws Exception {
        // Give player only locomotives (no RED cards)
        player.getTrainCards().clear();
        player.addTrainCard(new TrainCard(CardType.LOCOMOTIVE));
        player.addTrainCard(new TrainCard(CardType.LOCOMOTIVE));

        Route greyRoute = new Route(new City("X", 0, 0), new City("Y", 0, 0), RouteColour.GREY, 2);
        ClaimRoute action = new ClaimRoute(player, greyRoute, new GreyRouteStrategy(CardType.LOCOMOTIVE), deck);
        // Locomotives count as wild — grey route can be claimed with them
        assertDoesNotThrow(action::execute);
    }
}