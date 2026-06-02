package engine;

import player.Player;
import javax.swing.Timer;

/**
 * Manages each player's countdown clock for the duration of the game.
 *
 * <p>Uses a Swing Timer so all callbacks fire on the Event Dispatch Thread,
 * keeping UI updates thread-safe without extra synchronisation.
 *
 * <p>Responsibilities:
 * <ul>
 *   <li>Decrement the active player's remaining time once per second.</li>
 *   <li>Notify observers via {@link GameEventBus#fireTimerTick()} on every tick.</li>
 *   <li>Invoke the expiry callback when the active player's time reaches zero.</li>
 * </ul>
 */
public class TurnTimer {

    // tick on every second
    private static final int TICK_MS = 1000;

    private final GameEventBus eventBus;
    private final Runnable     onExpired;
    private final Timer        swingTimer;
    private Player             currentPlayer;

    /**
     * Constructs a TurnTimer that fires tick events on the given bus and calls
     * {@code onExpired} when the active player's clock reaches zero.
     *
     * @param eventBus  the bus used to broadcast timer-tick events to all listeners
     * @param onExpired callback invoked (on the EDT) when a player's time expires
     */
    public TurnTimer(GameEventBus eventBus, Runnable onExpired) {
        this.eventBus   = eventBus;
        this.onExpired  = onExpired;
        this.swingTimer = new Timer(TICK_MS, e -> tick());
        this.swingTimer.setRepeats(true);
    }

    /**
     * Starts (or resumes) the clock for the given player.
     *
     * @param player the player whose clock should run
     */
    public void start(Player player) {
        this.currentPlayer = player;
        swingTimer.start();
    }

    /**
     * Pauses the clock without resetting the active player's remaining time.
     */
    public void pause() {
        swingTimer.stop();
    }

    private void tick() {
        currentPlayer.decrementTime(TICK_MS);
        eventBus.fireTimerTick();
        if (currentPlayer.isTimeExpired()) {
            swingTimer.stop();
            onExpired.run();
        }
    }
}