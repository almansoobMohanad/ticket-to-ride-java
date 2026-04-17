package actions;
import player.Player;

public abstract class Action {
    public abstract void validate() throws Exception;

    public abstract void execute() throws Exception;

    public abstract Player getPlayer();
}
