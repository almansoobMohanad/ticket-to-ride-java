package actions;

import cards.DestinationCard;
import cards.DestinationDeck;
import cards.LondonDestinationCards;
import map.LondonGameMap;
import player.Player;
import player.PlayerColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DrawDestinationActionTest {

    private Player player;
    private DestinationDeck deck;

    @BeforeEach
    void setUp() {
        player = new Player(1, PlayerColor.RED);
        LondonGameMap map = new LondonGameMap();
        deck = new DestinationDeck(new LondonDestinationCards().create(map.getCityRepository()));
    }

    @Test
    void execute_addsDestinationCardToPlayer() throws Exception {
        DrawDestinationAction action = new DrawDestinationAction(player, deck);
        action.execute();
        assertEquals(1, player.getDestCards().size());
    }

    @Test
    void execute_multipleDraws_addsMultipleCards() throws Exception {
        for (int i = 0; i < 3; i++) {
            new DrawDestinationAction(player, deck).execute();
        }
        assertEquals(3, player.getDestCards().size());
    }

    @Test
    void getDrawnCard_returnsLastCardAddedToHand() throws Exception {
        DrawDestinationAction action = new DrawDestinationAction(player, deck);
        action.execute();

        DestinationCard drawn = action.getDrawnCard();
        assertNotNull(drawn);
        assertEquals(drawn, player.getDestCards().get(0));
    }

    @Test
    void getDrawnCard_afterMultipleDraws_returnsLatestCard() throws Exception {
        DrawDestinationAction first  = new DrawDestinationAction(player, deck);
        DrawDestinationAction second = new DrawDestinationAction(player, deck);
        first.execute();
        second.execute();

        assertEquals(second.getDrawnCard(), player.getDestCards().get(1));
    }

    @Test
    void validate_doesNotThrow() {
        DrawDestinationAction action = new DrawDestinationAction(player, deck);
        assertDoesNotThrow(action::validate);
    }

    @Test
    void getPlayer_returnsCorrectPlayer() {
        DrawDestinationAction action = new DrawDestinationAction(player, deck);
        assertEquals(player, action.getPlayer());
    }
}