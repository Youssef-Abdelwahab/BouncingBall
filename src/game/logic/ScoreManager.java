// src/game/logic/ScoreManager.java
package game.logic;

public class ScoreManager {
    private int score = 0;

    public void addScore(int points) {
        score += points;
    }

    public int getScore() {
        return score;
    }
}