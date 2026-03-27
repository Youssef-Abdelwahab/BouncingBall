// src/game/HighScoreMenu.java
package game;

import game.storage.HighScoreSaver;
import game.logic.GameState;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class HighScoreMenu extends JPanel {
    private GameWindow window;
    private GameState gameState;
    private List<game.storage.HighScore> highScores;

    public HighScoreMenu(GameWindow window, GameState gameState) {
        this.window = window;
        this.gameState = gameState;
        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);
    }

    public void loadHighScores() {
        removeAll();
        HighScoreSaver saver = new HighScoreSaver();
        highScores = saver.loadHighScores();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = GridBagConstraints.RELATIVE;
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel title = new JLabel("High Scores");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(Color.WHITE);
        add(title, gbc);

        for (int i = 0; i < highScores.size(); i++) {
            game.storage.HighScore hs = highScores.get(i);
            JLabel scoreLabel = new JLabel((i + 1) + ". " + hs.getName() + " - " + hs.getScore());
            scoreLabel.setFont(new Font("Arial", Font.PLAIN, 18));
            scoreLabel.setForeground(Color.WHITE);
            add(scoreLabel, gbc);
        }

        JButton backButton = new JButton("Back");
        backButton.setPreferredSize(new Dimension(200, 50));
        backButton.setFont(new Font("Arial", Font.PLAIN, 18));
        backButton.addActionListener(e -> window.showMainMenu());
        add(backButton, gbc);

        revalidate();
        repaint();
    }
}