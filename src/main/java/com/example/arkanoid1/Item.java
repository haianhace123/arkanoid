package com.example.arkanoid1;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class Item {
    private double x;
    private double y;
    private double size = 20;
    private Image img;
    private String type;
    private boolean active = true;
    private double dy = 2.8;
    private String effect;

    public Item(double x, double y, String type) {
        this.x = x;
        this.y = y;
        this.type = type;
        this.effect = generateEffect(type);
        loadImage();
    }

    private void loadImage() {
        try {
            switch (type) {
                case "health":
                    img = new Image(getClass().getResource(
                            "/com/example/arkanoid1/images/healthItem.gif").toExternalForm());
                    break;
                case "powerItem":
                    img = new Image(getClass().getResource(
                            "/com/example/arkanoid1/images/powerItem.gif").toExternalForm());
                    break;
                case "bombItem":
                    img = new Image(getClass().getResource(
                            "/com/example/arkanoid1/images/bombItem.gif").toExternalForm());
                    this.dy = 4.5;
                    break;
                case "secretBox":
                    img = new Image(getClass().getResource(
                            "/com/example/arkanoid1/images/secretBox.gif").toExternalForm());
                    break;
                default:
                    img = null;
            }
        } catch (Exception e) {
            System.out.println("Không tìm thấy ảnh cho item: " + type);
        }
    }

    private String generateEffect(String type) {
        switch (type) {
            case "powerItem":
                String[] powerOptions = {"x2Paddle", "x2SpeedPoint", "shooting", "balls"};
                return powerOptions[(int) (Math.random() * powerOptions.length)];
            case "secretBox":
                String[] secretOptions = {"halfPaddle", "minusHealth", "shooting", "balls", "x2Paddle"};
                return secretOptions[(int) (Math.random() * secretOptions.length)];
            case "bombItem":
                return "bomb";
            default:
                return "health";
        }
    }

    public void update() {
        if (active) {
            y += dy;
        }
    }

    public void render(GraphicsContext gc) {
        if (!active) {
            return;
        }

        double renderSize = type.equals("bombItem") ? 36 : 24;
        double half = renderSize / 2;

        if (img != null) {
            gc.drawImage(img, x - half, y - half, renderSize, renderSize);
        } else {
            gc.setFill(type.equals("bombItem") ? Color.RED : Color.LIGHTBLUE);
            gc.fillOval(x - half, y - half, renderSize, renderSize);
        }
    }

    public boolean intersects(double px, double py, double pw, double ph) {
        return active &&
                x + 12 > px &&
                x - 12 < px + pw &&
                y + 12 > py &&
                y - 12 < py + ph;
    }

    public void deactivate() {
        active = false;
    }

    public boolean isActive() {
        return active;
    }

    public double getY() {
        return y;
    }

    public String getEffect() {
        return effect;
    }
}