package Action;
import Player.Player;

public interface Action {
    void validate() throws Exception;
    void execute() throws Exception;
    Player getPlayer();
}
