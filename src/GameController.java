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

    // public void onRouteClicked(Route route) {
    //     Action action = new ClaimRoute(engine.getCurrentPlayer(), route, engine.getModel());
    //     engine.executeAction(action);
    // }

    // public void onDrawTrainCard(int faceUpIndex) {
    //     Action action = new DrawTrainCard(engine.getCurrentPlayer(), faceUpIndex, engine.getModel());
    //     engine.executeAction(action);
    // }

    // public void onDrawDestinationCards() {
    //     Action action = new DrawDestinationCard(engine.getCurrentPlayer(), engine.getModel());
    //     engine.executeAction(action);
    // }
}