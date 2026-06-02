package engine;

/**
 * Immutable record of a single game event for display in the action log.
 *
 * <p>A {@code SUCCESS} entry describes a completed action; a {@code REJECTED}
 * entry explains why an attempted action was refused.
 */
public class LogEntry {

    public enum Type { SUCCESS, REJECTED }

    private final String message;
    private final Type   type;

    /**
     * Constructs a log entry.
     *
     * @param message human-readable description of the action or rejection reason
     * @param type    whether the action succeeded or was refused
     */
    public LogEntry(String message, Type type) {
        this.message = message;
        this.type    = type;
    }

    /** Returns the human-readable message. */
    public String getMessage() { return message; }

    /** Returns whether this entry represents a success or a rejection. */
    public Type getType() { return type; }
}