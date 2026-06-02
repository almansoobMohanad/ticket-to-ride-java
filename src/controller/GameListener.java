package controller;

/**
 * Observer interface for reacting to game state changes.
 * Implement this and register with engine.GameEngine to receive
 * notifications when turns change, moves are made, or the game ends.
 */
public interface GameListener {
    /**
     * Invoked when the game has started.
     */
    void onGameStarted();

    /**
     * Invoked after a valid move has been completed.
     */
    void onMoveMade();

    /**
     * Invoked when the active player changes.
     */
    void onTurnChanged();

    /**
     * Invoked when the game reaches its end condition.
     */
    void onGameOver();

    /**
     * Invoked once per second while a player's turn clock is running.
     * Default implementation is empty so existing listeners need not override.
     */
    default void onTimerTick() {}
}