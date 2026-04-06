package Player;

import javax.smartcardio.Card;
import java.util.ArrayList;

public class Player {
    private int trainCarPieces;
    private int playerNo;
    private ArrayList<Card> trainCards;
    private ArrayList<Card> destinationCards;
    private int score;
    private Colour playerColour;

    public Player(int playerNo, Colour playerColour) {
        this.playerNo = playerNo;
        this.playerColour = playerColour;
        this.trainCarPieces = 45; // Assuming each player starts with 45 train car pieces
        this.score = 0; // Initial score
        this.trainCards = new ArrayList<>();
        this.destinationCards = new ArrayList<>();
    }
}
