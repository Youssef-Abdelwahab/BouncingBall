// src/game/logic/AIController.java
package game.logic;

import game.objects.Ball;
import game.objects.Paddle;

public class AIController {
    private Paddle paddle;
    private Ball ball;
    private int speed;

    public AIController(Paddle paddle, Ball ball, int speed) {
        this.paddle = paddle;
        this.ball = ball;
        this.speed = speed;
    }

    public void update() {
        double ballX = ball.getX();
        double paddleX = paddle.getX() + paddle.getWidth() / 2;
        if (ballX > paddleX) {
            paddle.moveRight(speed);
        } else if (ballX < paddleX) {
            paddle.moveLeft(speed);
        }
    }
}