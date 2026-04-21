import actions.Action;
import actions.CardSelectionStrategy;
import actions.ClaimRoute;
import actions.ColourRouteStrategy;
import actions.GreyRouteStrategy;
import cards.CardType;
import cards.TrainCard;
import map.Route;
import map.RouteColour;
import Player.Player;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Bridges user input from the view to the engine.
 * Receives interactions from GameWindow, passes them to GameEngine,
 * and instructs the view to refresh when game state changes.
 */
public class GameController implements GameListener {
    private final GameEngine engine;
    private final GameWindow view;

    public GameController(GameEngine engine, GameWindow view) {
        this.engine = engine;
        this.view   = view;
        this.engine.addListener(this);
    }

    // --- GameListener — called by engine after state changes ---

    @Override
    public void onGameStarted() {
        view.refresh();
    }

    @Override
    public void onMoveMade() {
        view.refresh();
    }

    @Override
    public void onTurnChanged() {
        view.refresh();
    }

    @Override
    public void onGameOver() {
        view.showGameOver(engine.getModel().getCurrentPlayerName());
    }

    // --- Called by GameWindow when user interacts ---
    // Teammates' action classes plug in here as they deliver them

    public void onRouteClicked(Route route) {
        CardSelectionStrategy strategy;

        if (route.getColour() == RouteColour.GREY) {
            Player current = engine.getCurrentPlayer();
            int distance   = route.getDistance();

            // Count locomotives
            long locomotives = current.getTrainCards().stream()
                    .filter(c -> c.getCardType() == CardType.LOCOMOTIVE)
                    .count();

            // Only show colours where colourCount + locomotives >= distance
            List<CardType> availableColour = current.getTrainCards().stream()
                    .map(TrainCard::getCardType)
                    .filter(c -> c != CardType.LOCOMOTIVE)
                    .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                    .entrySet().stream()
                    .filter(e -> e.getValue() + locomotives >= distance)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());

            if (availableColour.isEmpty()) {
                view.showError("You don't have enough cards to claim this grey route.");
                return;
            }

            CardType chosen = view.showColourPicker(availableColour, distance);
            if (chosen == null) return; // user cancelled
            strategy = new GreyRouteStrategy(chosen);
        } else {
            strategy = new ColourRouteStrategy();
        }

        // Pass null for trainCardDeck until GameModel exposes getTrainCardDeck()
        Action action = new ClaimRoute(engine.getCurrentPlayer(), route, strategy, null);
        try {
            engine.executeAction(action);
        } catch (Exception e) {
            view.showError(e.getMessage());
        }
    }


    // public void onDrawTrainCard(int faceUpIndex) {
    //     Action action = new DrawTrainCard(engine.getCurrentPlayer(), faceUpIndex, engine.getModel());
    //     engine.executeAction(action);
    // }

    // public void onDrawDestinationCards() {
    //     Action action = new DrawDestinationCard(engine.getCurrentPlayer(), engine.getModel());
    //     engine.executeAction(action);
    // }
}