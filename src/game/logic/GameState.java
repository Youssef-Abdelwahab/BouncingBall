// src/game/logic/GameState.java
package game.logic;

public class GameState {
    private String playerMode = "single";
    private String difficulty = "medium";

    public String getPlayerMode() {
        return playerMode;
    }

    public void setPlayerMode(String playerMode) {
        this.playerMode = playerMode;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}