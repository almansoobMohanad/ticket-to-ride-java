package actions;

import cards.FaceUpPile;
import cards.TrainCard;
import cards.TrainCardDeck;
import player.Player;
import player.PlayerColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class DrawTrainFaceUpActionTest {

    private Player player;
    private TrainCardDeck deck;
    private FaceUpPile pile;

    @BeforeEach
    void setUp() {
        player = new Player(1, PlayerColor.RED);
        deck = new TrainCardDeck();
        pile = new FaceUpPile(deck);
    }

    @Test
    void execute_addsCardToPlayerHand() throws Exception {
        DrawTrainFaceUpAction action = new DrawTrainFaceUpAction(player, pile, 0, false);
        action.execute();
        assertEquals(1, player.getTrainCards().size());
    }

    @Test
    void execute_addsTheCorrectCard() throws Exception {
        TrainCard expected = pile.getFaceUpCard(0);
        DrawTrainFaceUpAction action = new DrawTrainFaceUpAction(player, pile, 0, false);
        action.execute();
        assertEquals(expected, player.getTrainCards().get(0));
    }

    @Test
    void validate_throwsForOutOfBoundsIndex() {
        DrawTrainFaceUpAction action = new DrawTrainFaceUpAction(player, pile, 5, false);
        assertThrows(Exception.class, action::validate);
    }

    @Test
    void validate_throwsWhenLocomotiveDrawnAsSecondCard() {
        int locoIndex = findLocomotiveIndex();
        assumeTrue(locoIndex >= 0, "No locomotive in face-up pile — skipping");

        DrawTrainFaceUpAction action = new DrawTrainFaceUpAction(player, pile, locoIndex, true);
        assertThrows(Exception.class, action::validate);
    }

    @Test
    void validate_allowsLocomotiveAsFirstCard() {
        int locoIndex = findLocomotiveIndex();
        assumeTrue(locoIndex >= 0, "No locomotive in face-up pile — skipping");

        DrawTrainFaceUpAction action = new DrawTrainFaceUpAction(player, pile, locoIndex, false);
        assertDoesNotThrow(action::validate);
    }

    @Test
    void wasLocomotive_returnsTrueForLocomotiveCard() {
        int locoIndex = findLocomotiveIndex();
        assumeTrue(locoIndex >= 0, "No locomotive in face-up pile — skipping");

        DrawTrainFaceUpAction action = new DrawTrainFaceUpAction(player, pile, locoIndex, false);
        assertTrue(action.wasLocomotive());
    }

    @Test
    void wasLocomotive_returnsFalseForColourCard() {
        int colourIndex = findNonLocomotiveIndex();
        assumeTrue(colourIndex >= 0, "No colour card in face-up pile — skipping");

        DrawTrainFaceUpAction action = new DrawTrainFaceUpAction(player, pile, colourIndex, false);
        assertFalse(action.wasLocomotive());
    }

    @Test
    void getPlayer_returnsCorrectPlayer() {
        DrawTrainFaceUpAction action = new DrawTrainFaceUpAction(player, pile, 0, false);
        assertEquals(player, action.getPlayer());
    }

    // --- Helpers ---

    private int findLocomotiveIndex() {
        for (int i = 0; i < 5; i++) {
            TrainCard card = pile.getFaceUpCard(i);
            if (card != null && card.getType().isLocomotive()) return i;
        }
        return -1;
    }

    private int findNonLocomotiveIndex() {
        for (int i = 0; i < 5; i++) {
            TrainCard card = pile.getFaceUpCard(i);
            if (card != null && !card.getType().isLocomotive()) return i;
        }
        return -1;
    }
}