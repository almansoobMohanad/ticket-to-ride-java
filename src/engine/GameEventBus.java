package engine;

import controller.GameListener;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages observer registration and event dispatch for game state changes.
 * Extracted from GameEngine to give it a single, focused responsibility.
 */
public class GameEventBus {
    private final List<GameListener> listeners = new ArrayList<>();

    public void addListener(GameListener listener) {
        listeners.add(listener);
    }

    public void fireGameStarted()  { listeners.forEach(GameListener::onGameStarted); }
    public void fireMoveMade()     { listeners.forEach(GameListener::onMoveMade); }
    public void fireTurnChanged()  { listeners.forEach(GameListener::onTurnChanged); }
    public void fireGameOver()     { listeners.forEach(GameListener::onGameOver); }
    public void fireTimerTick()    { listeners.forEach(GameListener::onTimerTick); }
    public void fireActionLogged(LogEntry entry) { listeners.forEach(l -> l.onActionLogged(entry)); }
}