package com.example.arkanoid1;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class Bullet {
    public double x;
    public double y;
    public double width = 6;
    public double height = 14;
    public double speed = 10;
    public boolean active = true;
    private Image img;

    public Bullet(double x, double y) {
        this.x = x;
        this.y = y;

        try {
            img = new Image(getClass().getResource(
                    "/com/example/arkanoid1/images/bullet.jpg").toExternalForm());
        } catch (Exception e) {
            System.out.println("Không tìm thấy ảnh bullet.jpg");
        }
    }

    public void update() {
        if (!active) {
            return;
        }
        y -= speed;
        if (y + height < 0) {
            active = false;
        }
    }

    public void render(GraphicsContext gc) {
        if (!active) {
            return;
        }
        if (img != null) {
            gc.drawImage(img, x, y, width, height);
        } else {
            gc.setFill(Color.YELLOW);
            gc.fillRect(x, y, width, height);
        }
    }

    public boolean intersects(Wall wall) {
        return !wall.isRemoved &&
                x < wall.x + wall.width &&
                x + width > wall.x &&
                y < wall.y + wall.height &&
                y + height > wall.y;
    }
}