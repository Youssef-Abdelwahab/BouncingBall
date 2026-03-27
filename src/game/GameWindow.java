// src/game/GameWindow.java
package game;

import game.logic.GameState;

import javax.swing.*;
import java.awt.*;

public class GameWindow extends JFrame {
    private CardLayout cardLayout;
    private JPanel container;
    private MainMenu mainMenu;
    private SettingsMenu settingsMenu;
    private PlayerModeMenu playerModeMenu;
    private DifficultyMenu difficultyMenu;
    private HighScoreMenu highScoreMenu;
    private GamePanel gamePanel;
    private GameState gameState;

    public GameWindow() {
        setTitle("Bouncing Ball Game");
        setSize(1300,800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);


        gameState = new GameState();

        cardLayout = new CardLayout();
        container = new JPanel(cardLayout);

        mainMenu = new MainMenu(this, gameState);
        settingsMenu = new SettingsMenu(this, gameState);
        playerModeMenu = new PlayerModeMenu(this, gameState);
        difficultyMenu = new DifficultyMenu(this, gameState);
        highScoreMenu = new HighScoreMenu(this, gameState);

        container.add(mainMenu, "MainMenu");
        container.add(settingsMenu, "SettingsMenu");
        container.add(playerModeMenu, "PlayerModeMenu");
        container.add(difficultyMenu, "DifficultyMenu");
        container.add(highScoreMenu, "HighScoreMenu");

        add(container);
        showMainMenu();
    }

    public void startGame() {
        if (gamePanel != null) {
            container.remove(gamePanel);
        }
        gamePanel = new GamePanel(this, gameState);
        container.add(gamePanel, "GamePanel");
        cardLayout.show(container, "GamePanel");
            gamePanel.initializeGame();
            gamePanel.requestFocusInWindow();
            gamePanel.startGameLoop();
    }

    public void showMainMenu() {
        cardLayout.show(container, "MainMenu");
    }

    public void showSettingsMenu() {
        cardLayout.show(container, "SettingsMenu");
    }

    public void showPlayerModeMenu() {
        cardLayout.show(container, "PlayerModeMenu");
    }

    public void showDifficultyMenu() {
        cardLayout.show(container, "DifficultyMenu");
    }

    public void showHighScoreMenu() {
        highScoreMenu.loadHighScores();
        cardLayout.show(container, "HighScoreMenu");
    }

    public void showCredits() {
        JOptionPane.showMessageDialog(this, "Developed with Java Swing\nBy Youssef Abdelwahab", "Credits", JOptionPane.INFORMATION_MESSAGE);
    }

    public void exitGame() {
        System.exit(0);
    }
}