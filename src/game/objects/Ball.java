// src/game/objects/Ball.java
package game.objects;

import java.awt.*;
import java.awt.geom.Ellipse2D;

public class Ball {
    private double x, y;
    private int radius;
    private double dx, dy;
    private final int initialSpeed;

    public Ball(int x, int y, int radius, int speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
//        this.dx = speed;
        this.dy = -speed; // Start going up
//      this.dy = +speed; // Start going down
        this.initialSpeed = speed;
    }

    public void update(int width, int height) {
        x += dx;
        y += dy;

        // Wall collisions
        if (x - radius < 0 || x + radius > width) {
            dx = -dx;
        }
        if (y - radius < 0) {
            dy = -dy;
        }
    }

    public void bounceOffPaddle(Paddle paddle) {

        double speed = initialSpeed;

        if (this.dx == 0) {
            int r = (int)(Math.random() * 3);
            if (r == 0) {
                this.dx = -(Math.random() * speed);
                this.dy = -Math.abs(Math.sqrt(speed * speed - this.dx * this.dx));
            } else if (r == 1) {
                this.dx = Math.random() * speed;
                this.dy = -Math.abs(Math.sqrt(speed * speed - this.dx * this.dx));
            } else {
                this.dx = 0;
                this.dy = -Math.abs(Math.sqrt(speed * speed - this.dx * this.dx));
            }
        } else if (this.dx < 0) {
            this.dx = -(Math.random() * speed);
            this.dy = -Math.abs(Math.sqrt(speed * speed - this.dx * this.dx));
        } else {
            this.dx = Math.random() * speed;
            this.dy = -Math.abs(Math.sqrt(speed * speed - Math.pow(this.dx, 2)));
        }
    }

    public void reverseY() {
        this.dy = -this.dy;
    }

    public void reverseX() {
        this.dx = -this.dx;
    }

    public void draw(Graphics2D g2d) {
        // Gradient
        GradientPaint gp = new GradientPaint((float)x - radius, (float)y - radius, Color.WHITE, (float)x + radius, (float)y + radius, Color.GRAY);
        g2d.setPaint(gp);
        g2d.fill(new Ellipse2D.Double(x - radius, y - radius, radius * 2, radius * 2));

        // Shadow
        g2d.setColor(new Color(0, 0, 0, 100));
        g2d.fill(new Ellipse2D.Double(x - radius + 2, y - radius + 2, radius * 2, radius * 2));
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public int getRadius() {
        return radius;
    }

    public Rectangle getBounds() {
        return new Rectangle((int)(x - radius), (int)(y - radius), radius * 2, radius * 2);
    }

    public void reset(double centerX, double centerY, int speed) {
        this.x = centerX;
        this.y = centerY;
        this.dy = -speed;
    }
}