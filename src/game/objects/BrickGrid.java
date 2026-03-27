// src/game/objects/BrickGrid.java
package game.objects;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class BrickGrid {
    private List<Brick> bricks = new ArrayList<>();

    public BrickGrid(int rows, int cols, int screenWidth) {
        int brickWidth = 70;
        int brickHeight = 20;
        int padding = 5;
        int offsetX = (screenWidth - (cols * (brickWidth + padding))) / 2;
        int offsetY = 100; // Start from top

        for (int row = 0; row < rows; row++) {
            Color color = new Color(255 - row * 30, 0, 0); // Vary color per row
            for (int col = 0; col < cols; col++) {
                int x = offsetX + col * (brickWidth + padding);
                int y = offsetY + row * (brickHeight + padding);
                bricks.add(new Brick(x, y, brickWidth, brickHeight, color));
            }
        }
    }

    public void draw(Graphics2D g2d) {
        for (Brick brick : bricks) {
            brick.draw(g2d);
        }
    }

    public List<Brick> getBricks() {
        return bricks;
    }

    public boolean allBricksDestroyed() {
        return bricks.stream().allMatch(Brick::isDestroyed);
    }
}