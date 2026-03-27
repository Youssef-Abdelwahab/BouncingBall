// src/game/SettingsMenu.java
package game;

import game.logic.GameState;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SettingsMenu extends JPanel {
    private GameWindow window;
    private GameState gameState;

    public SettingsMenu(GameWindow window, GameState gameState) {
        this.window = window;
        this.gameState = gameState;
        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = GridBagConstraints.RELATIVE;
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel title = new JLabel("Settings");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(Color.WHITE);
        add(title, gbc);

        // Example settings: Sound, Theme, etc. (placeholders since no sound/theme implemented)
        String[] settingsButtons = {"Toggle Sound (Placeholder)", "Toggle Theme (Placeholder)", "Back"};
        for (String text : settingsButtons) {
            JButton button = new JButton(text);
            button.setPreferredSize(new Dimension(250, 50));
            button.setFont(new Font("Arial", Font.PLAIN, 18));
            button.addActionListener(new SettingsActionListener());
            add(button, gbc);
        }
    }

    private class SettingsActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            if (command.equals("Back")) {
                window.showMainMenu();
            }
            // Other settings actions can be added here
        }
    }
}