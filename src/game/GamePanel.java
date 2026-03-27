// src/game/GamePanel.java
package game;

import game.logic.AIController;
import game.logic.CollisionManager;
import game.logic.ScoreManager;
import game.objects.Ball;
import game.objects.BrickGrid;
import game.objects.Paddle;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Set;
import game.logic.GameState;

public class GamePanel extends JPanel implements Runnable {
    private GameWindow window;
    private GameState gameState;
    private Ball ball;
    private Paddle playerPaddle;
    private Paddle secondPaddle; // For two players or AI
    private BrickGrid brickGrid;
    private CollisionManager collisionManager;
    private ScoreManager scoreManager;
    private AIController aiController;
    private Thread gameThread;
    private Set<Integer> pressedKeys = new HashSet<>();
    private int lives;
    private boolean gameEnded = false;
    private long startTime;
    private long elapsedTime;
    private String timerText = "00:00";
    private boolean timerRunning = false;

    public GamePanel(GameWindow window, GameState gameState) {
        this.window = window;
        this.gameState = gameState;
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new KeyHandler());

        initializeGame();
    }

    public void initializeGame() {
        int width = getWidth();
        int height = getHeight();
        if (width == 0) {
            width = 1300;
            height = 800;
        }

        // Difficulty parameters
        String diff = gameState.getDifficulty();
        int ballSpeed = diff.equals("easy") ? 3 : diff.equals("medium") ? 5 : 8;
        int paddleWidth = diff.equals("easy") ? 150 : diff.equals("medium") ? 100 : 50;
        int aiSpeed = diff.equals("easy") ? 4 : diff.equals("medium") ? 6 : 8;
        int brickRows = diff.equals("easy") ? 3 : diff.equals("medium") ? 5 : 7;

        lives = 3;

        ball = new Ball(width / 2, height / 2, 10, ballSpeed);
        brickGrid = new BrickGrid(brickRows, width/100, width);
        scoreManager = new ScoreManager();
        collisionManager = new CollisionManager(ball, brickGrid, scoreManager, gameState);

        String mode = gameState.getPlayerMode();
        if (mode.equals("single")) {
            playerPaddle = new Paddle(width / 2 - paddleWidth / 2, height - 30, paddleWidth, 10);
            collisionManager.setBottomPaddle(playerPaddle);
        } else {
            playerPaddle = new Paddle(width / 2 - paddleWidth / 2, height - 40, paddleWidth, 10); // Top
            secondPaddle = new Paddle(width / 2 - paddleWidth / 2, height - 20, paddleWidth, 10); // Bottom
            collisionManager.setTopPaddle(playerPaddle);
            collisionManager.setBottomPaddle(secondPaddle);
            if (mode.equals("computer")) {
                aiController = new AIController(secondPaddle, ball, aiSpeed);
            }
        }

        startTime = System.currentTimeMillis();
        timerRunning = true;
    }

    public void startGameLoop() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        long lastTime = System.nanoTime();
        double amountOfTicks = 60.0;
        double ns = 1000000000 / amountOfTicks;
        double delta = 0;
        while (true) {
            long now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;
            if (delta >= 1) {
                update();
                repaint();
                delta--;
            }
        }
    }

    private void update() {

        if (timerRunning) {
            elapsedTime = System.currentTimeMillis() - startTime;
            long seconds = elapsedTime / 1000;
            long minutes = seconds / 60;
            seconds = seconds % 60;
            timerText = String.format("%02d:%02d", minutes, seconds);
        }

        int paddleSpeed = 8;
        // Player paddles input
        if (playerPaddle != null) {
            if (pressedKeys.contains(KeyEvent.VK_LEFT)) {
                playerPaddle.moveLeft(paddleSpeed);
            }
            if (pressedKeys.contains(KeyEvent.VK_RIGHT)) {
                playerPaddle.moveRight(paddleSpeed);
            }
        }
        if (secondPaddle != null && gameState.getPlayerMode().equals("two")) {
            if (pressedKeys.contains(KeyEvent.VK_A)) {
                secondPaddle.moveLeft(paddleSpeed);
            }
            if (pressedKeys.contains(KeyEvent.VK_D)) {
                secondPaddle.moveRight(paddleSpeed);
            }
        }
        // Clamp paddles
        int panelWidth = getWidth();
        if (playerPaddle != null) {
            playerPaddle.clamp(0.0, panelWidth);
        }
        if (secondPaddle != null) {
            secondPaddle.clamp(0.0, panelWidth);
        }
        // AI update
        if (aiController != null) {
            aiController.update();
            secondPaddle.clamp(0.0, panelWidth);
        }
        // Ball update
        ball.update(panelWidth, getHeight());
        // Collisions
        collisionManager.checkCollisions(panelWidth, getHeight());
        // Handle lives / lose / win
        String mode = gameState.getPlayerMode();
        int panelHeight = getHeight();

        if (!gameEnded) {
            if (ball.getY() + ball.getRadius() > panelHeight) {
                lives--;
                if (lives <= 0) {
                    endGame(false);
                } else {
                    resetGame();
                }
                return;
            }

            // Win by bricks
            if (brickGrid.allBricksDestroyed()) {
                endGame(true);
                return;
            }
        }

    }


    private void endGame(boolean win) {
        timerRunning = false;
        gameEnded = true;
        if (win) {
            String name = JOptionPane.showInputDialog(this, "You Win!\nScore: " + scoreManager.getScore() + "\n\nEnter your name:", "Victory!", JOptionPane.INFORMATION_MESSAGE);
            if (name == null || name.trim().isEmpty()) {
                name = "Player";
            }
            new game.storage.HighScoreSaver().saveHighScore(name.trim(), scoreManager.getScore());
        } else {
            String name = JOptionPane.showInputDialog(this, "Game Over!\nScore: " + scoreManager.getScore() + "\n\nEnter your name:", "Game Over!", JOptionPane.ERROR_MESSAGE);
            new game.storage.HighScoreSaver().saveHighScore(name.trim(), scoreManager.getScore());
        }
        window.showMainMenu();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        ball.draw(g2d);
        if (playerPaddle != null) playerPaddle.draw(g2d);
        if (secondPaddle != null) secondPaddle.draw(g2d);
        brickGrid.draw(g2d);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 18));
        g2d.drawString("Score: " + scoreManager.getScore(), 10, 20);
        g2d.drawString("Lives: " + lives, 10, 45);
        g2d.drawString("Time: " + timerText, 10, 70);
    }

    private class KeyHandler extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            pressedKeys.add(e.getKeyCode());
            if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                window.showMainMenu();
            }
        }

        @Override
        public void keyReleased(KeyEvent e) {
            pressedKeys.remove(e.getKeyCode());
        }
    }

    private void resetGame() {
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        String diff = gameState.getDifficulty();
        int ballSpeed = diff.equals("easy") ? 3 : diff.equals("medium") ? 5 : 7;
        ball.reset(centerX, centerY, ballSpeed);
    }
}