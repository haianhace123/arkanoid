package com.example.arkanoid1;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class Item {
    private double x, y;
    private double dy = 3;
    private double size = 20;
    private Image img;
    private String type;
    private boolean active = true;

    public Item(double x, double y, String type) {
        this.x = x;
        this.y = y;
        this.type = type;

        try {
            switch (type) {
                case "health" -> img = new Image(
                        getClass().getResource("/com/example/arkanoid1/images/healthItem.gif").toExternalForm());
                case "balls" -> img = new Image(
                        getClass().getResource("/com/example/arkanoid1/images/ballsItem.gif").toExternalForm());
            }
        } catch (Exception e) {
            System.out.println("⚠ Không tìm thấy ảnh item: " + type);
        }
    }

    public void update() {
        if (active) y += dy;
    }

    public void render(GraphicsContext gc) {
        if (!active) return;

        if (img != null) {
            gc.drawImage(img, x, y, size, size);
        } else {
            gc.setFill(type.equals("health") ? Color.LIME : Color.CYAN);
            gc.fillOval(x, y, size, size);
        }
    }

    public boolean intersects(double px, double py, double pw, double ph) {
        return active && x + size > px && x < px + pw && y + size > py && y < py + ph;
    }

    public String getType() { return type; }
    public double getY() { return y; }
    public boolean isActive() { return active; }

    public void deactivate() {
        this.active = false;
    }
}
