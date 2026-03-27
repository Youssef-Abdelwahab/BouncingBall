// src/game/objects/Brick.java
package game.objects;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public class Brick {
    private int x, y, width, height;
    private Color color;
    private boolean destroyed = false;

    public Brick(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public void draw(Graphics2D g2d) {
        if (destroyed) return;

        // Gradient
        GradientPaint gp = new GradientPaint(x, y, color.brighter(), x, y + height, color.darker());
        g2d.setPaint(gp);
        g2d.fill(new Rectangle2D.Double(x, y, width, height));

        // Bevel
        g2d.setColor(color.darker().darker());
        g2d.drawLine(x, y + height, x + width, y + height);
        g2d.drawLine(x + width, y, x + width, y + height);

        g2d.setColor(color.brighter().brighter());
        g2d.drawLine(x, y, x + width, y);
        g2d.drawLine(x, y, x, y + height);

        // Shadow
        g2d.setColor(new Color(0, 0, 0, 100));
        g2d.fill(new Rectangle2D.Double(x + 2, y + height + 2, width, 2));
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public void destroy() {
        destroyed = true;
    }
}