package actions;

import cards.TrainCard;
import cards.TrainCardDeck;
import player.Player;
import player.PlayerColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DrawTrainFaceDownActionTest {

    private Player player;
    private TrainCardDeck deck;

    @BeforeEach
    void setUp() {
        player = new Player(1, PlayerColor.RED);
        deck = new TrainCardDeck();
    }

    @Test
    void execute_addsCardToPlayerHand() throws Exception {
        DrawTrainFaceDownAction action = new DrawTrainFaceDownAction(player, deck);
        action.execute();
        assertEquals(1, player.getTrainCards().size());
    }

    @Test
    void execute_addsCorrectCardFromDeck() throws Exception {
        DrawTrainFaceDownAction action = new DrawTrainFaceDownAction(player, deck);
        action.execute();
        assertNotNull(player.getTrainCards().getFirst());
    }

    @Test
    void execute_multipleDraws_addMultipleCards() throws Exception {
        for (int i = 0; i < 5; i++) {
            new DrawTrainFaceDownAction(player, deck).execute();
        }
        assertEquals(5, player.getTrainCards().size());
    }

    @Test
    void execute_throwsWhenDeckAndDiscardBothEmpty() throws Exception {
        // Draw all 110 cards to empty the deck
        List<TrainCard> drawn = new ArrayList<>();
        for (int i = 0; i < 110; i++) {
            drawn.add(deck.drawCardFromDeck());
        }
        // Do NOT discard — discard pile also empty

        DrawTrainFaceDownAction action = new DrawTrainFaceDownAction(player, deck);
        assertThrows(Exception.class, action::execute);
    }

    @Test
    void execute_reshufflesDiscardWhenDeckEmpty() throws Exception {
        // Draw all cards and discard them
        List<TrainCard> drawn = new ArrayList<>();
        for (int i = 0; i < 110; i++) {
            drawn.add(deck.drawCardFromDeck());
        }
        for (TrainCard card : drawn) {
            deck.discardCard(card);
        }
        // Deck is empty but discard pile has 110 cards — should reshuffle and draw
        DrawTrainFaceDownAction action = new DrawTrainFaceDownAction(player, deck);
        assertDoesNotThrow(action::execute);
        assertEquals(1, player.getTrainCards().size());
    }

    @Test
    void validate_doesNotThrow() {
        DrawTrainFaceDownAction action = new DrawTrainFaceDownAction(player, deck);
        assertDoesNotThrow(action::validate);
    }

    @Test
    void getPlayer_returnsCorrectPlayer() {
        DrawTrainFaceDownAction action = new DrawTrainFaceDownAction(player, deck);
        assertEquals(player, action.getPlayer());
    }
}