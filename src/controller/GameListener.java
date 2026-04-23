package controller;

/**
 * Observer interface for reacting to game state changes.
 * Implement this and register with engine.GameEngine to receive
 * notifications when turns change, moves are made, or the game ends.
 */
public interface GameListener {
    void onGameStarted();
    void onMoveMade();
    void onTurnChanged();
    void onGameOver();
}