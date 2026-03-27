// src/game/objects/Paddle.java
package game.objects;

import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class Paddle {
    private double x, y;
    private int width, height;

    public Paddle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void draw(Graphics2D g2d) {
        // Gradient
        GradientPaint gp = new GradientPaint((float)x, (float)y, Color.BLUE.brighter(), (float)x, (float)y + height, Color.BLUE.darker());
        g2d.setPaint(gp);
        g2d.fill(new RoundRectangle2D.Double(x, y, width, height, 10, 10));

        // Highlight
        g2d.setColor(new Color(255, 255, 255, 100));
        g2d.fill(new RoundRectangle2D.Double(x + 2, y + 2, width - 4, height / 2, 8, 8));

        // Shadow
        g2d.setColor(new Color(0, 0, 0, 100));
        g2d.fill(new RoundRectangle2D.Double(x + 2, y + 2, width, height, 10, 10));
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Rectangle getBounds() {
        return new Rectangle((int)x, (int)y, width, height);
    }

    public void clamp(double minX, double maxX) {
        if (x < minX) x = minX;
        if (x + width > maxX) x = maxX - width;
    }

    public void moveLeft(int speed) {
        x -= speed;
    }

    public void moveRight(int speed) {
        x += speed;
    }
}