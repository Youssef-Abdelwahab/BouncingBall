// src/game/PlayerModeMenu.java
package game;

import game.logic.GameState;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PlayerModeMenu extends JPanel {
    private GameWindow window;
    private GameState gameState;

    public PlayerModeMenu(GameWindow window, GameState gameState) {
        this.window = window;
        this.gameState = gameState;
        setLayout(new GridBagLayout());
        setBackground(new Color(191, 70, 243));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = GridBagConstraints.RELATIVE;
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel title = new JLabel("Player Mode");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(Color.WHITE);
        add(title, gbc);

        String[] modes = {"Single Player", "Two Players", "Human vs Computer", "Back"};
        for (String text : modes) {
            JButton button = new JButton(text);
            button.setPreferredSize(new Dimension(200, 50));
            button.setFont(new Font("Arial", Font.PLAIN, 18));
            button.addActionListener(new ModeActionListener());
            add(button, gbc);
        }
    }

    private class ModeActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            switch (command) {
                case "Single Player":
                    gameState.setPlayerMode("single");
                    break;
                case "Two Players":
                    gameState.setPlayerMode("two");
                    break;
                case "Human vs Computer":
                    gameState.setPlayerMode("computer");
                    break;
                case "Back":
                    window.showMainMenu();
                    return;
            }
            window.showMainMenu();
        }
    }
}