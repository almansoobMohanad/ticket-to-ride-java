package actions;
import player.Player;

/**
 * Abstract base class for all player actions in the game.
 *
 * <p>Every action follows a two-phase contract: {@link #validate()} checks
 * preconditions without mutating state, and {@link #execute()} applies the
 * action. Callers are expected to call {@code validate()} first; however,
 * some implementations re-validate internally inside {@code execute()} for
 * safety.
 */
public abstract class Action {

    /**
     * Verifies that this action is legal given the current game state.
     *
     * <p>Implementations must not mutate any state — this method is
     * safe to call multiple times.
     *
     * @throws Exception if the action would be illegal, with a human-readable message
     */
    public abstract void validate() throws Exception;

    /**
     * Applies the action, mutating game state accordingly.
     *
     * <p>{@link #validate()} should be called before this method. If
     * preconditions are not met, the behaviour is implementation-defined.
     *
     * @throws Exception if the action cannot be completed
     */
    public abstract void execute() throws Exception;

    /**
     * Returns the player who is performing this action.
     *
     * @return the acting player; never {@code null}
     */
    public abstract Player getPlayer();

    /**
     * Returns a human-readable description of this action for the action log.
     * Called after {@link #execute()} succeeds.
     *
     * @return a short past-tense description, e.g. "Player 1 drew a BLUE card."
     */
    public abstract String getDescription();
}
