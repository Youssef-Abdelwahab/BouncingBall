// src/game/logic/CollisionManager.java
package game.logic;

import game.objects.Ball;
import game.objects.Brick;
import game.objects.BrickGrid;
import game.objects.Paddle;

import java.awt.*;

public class CollisionManager {
    private Ball ball;
    private BrickGrid brickGrid;
    private ScoreManager scoreManager;
    private Paddle topPaddle;
    private Paddle bottomPaddle;
    private GameState gameState;
//    private boolean gameOver = false;

    public CollisionManager(Ball ball, BrickGrid brickGrid, ScoreManager scoreManager, GameState gameState) {
        this.ball = ball;
        this.brickGrid = brickGrid;
        this.scoreManager = scoreManager;
        this.gameState = gameState;
    }

    public void setTopPaddle(Paddle topPaddle) {
        this.topPaddle = topPaddle;
    }

    public void setBottomPaddle(Paddle bottomPaddle) {
        this.bottomPaddle = bottomPaddle;
    }

    public void checkCollisions(int width, int height) {
        // Top paddle collision
        if (topPaddle != null && ball.getBounds().intersects(topPaddle.getBounds())) {
            ball.bounceOffPaddle(topPaddle);
            ball.setY(topPaddle.getY() - ball.getRadius());
            return;
        }
        // Bottom paddle collision
        if (bottomPaddle != null && ball.getBounds().intersects(bottomPaddle.getBounds())) {
            ball.bounceOffPaddle(bottomPaddle);
            ball.setY(bottomPaddle.getY() - ball.getRadius());
            return;
        }
        // Brick collisions
        for (Brick brick : brickGrid.getBricks()) {
            if (!brick.isDestroyed() && ball.getBounds().intersects(brick.getBounds())) {
                brick.destroy();
                scoreManager.addScore(10);
                ball.reverseY();
                return;
            }
        }
    }
}