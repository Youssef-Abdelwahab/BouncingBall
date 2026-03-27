// src/game/DifficultyMenu.java
package game;

import game.logic.GameState;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DifficultyMenu extends JPanel {
    private GameWindow window;
    private GameState gameState;

    public DifficultyMenu(GameWindow window, GameState gameState) {
        this.window = window;
        this.gameState = gameState;
        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = GridBagConstraints.RELATIVE;
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel title = new JLabel("Difficulty");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(Color.WHITE);
        add(title, gbc);

        String[] difficulties = {"Easy", "Medium", "Hard", "Back"};
        for (String text : difficulties) {
            JButton button = new JButton(text);
            button.setPreferredSize(new Dimension(200, 50));
            button.setFont(new Font("Arial", Font.PLAIN, 18));
            button.addActionListener(new DifficultyActionListener());
            add(button, gbc);
        }
    }

    private class DifficultyActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            switch (command) {
                case "Easy":
                    gameState.setDifficulty("easy");
                    break;
                case "Medium":
                    gameState.setDifficulty("medium");
                    break;
                case "Hard":
                    gameState.setDifficulty("hard");
                    break;
                case "Back":
                    window.showMainMenu();
                    return;
            }
            window.startGame();
        }
    }
}