/**
 * Game logic for Dice Roller
 * Handles dice rolling and score management
 */
public class DiceGame {
    private int score;

    public DiceGame() {
        this.score = 0;
    }

    public int rollDice() {
        return (int) (Math.random() * 6) + 1;
    }

    public void addScore(int points) {
        this.score += points;
    }

    public int getScore() {
        return score;
    }

    public void resetScore() {
        this.score = 0;
    }
}
