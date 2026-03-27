// src/game/MainMenu.java
package game;

import game.logic.GameState;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainMenu extends JPanel {
    private GameWindow window;
    private GameState gameState;

    public MainMenu(GameWindow window, GameState gameState) {
        this.window = window;
        this.gameState = gameState;
        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = GridBagConstraints.RELATIVE;
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel title = new JLabel("Bouncing Ball Game");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(Color.WHITE);
        add(title, gbc);

        String[] buttons = {"Start Game", "Player Mode", "High Scores", "Credits", "Settings", "Exit"};
        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setPreferredSize(new Dimension(200, 50));
            button.setFont(new Font("Arial", Font.PLAIN, 18));
            button.addActionListener(new MenuActionListener());
            add(button, gbc);
        }
    }

    private class MenuActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            switch (command) {
                case "Start Game":
                    window.showDifficultyMenu();
                    break;
                case "Player Mode":
                    window.showPlayerModeMenu();
                    break;
                case "Settings":
                    window.showSettingsMenu();
                    break;
                case "High Scores":
                    window.showHighScoreMenu();
                    break;
                case "Credits":
                    window.showCredits();
                    break;
                case "Exit":
                    window.exitGame();
                    break;
            }
        }
    }
}