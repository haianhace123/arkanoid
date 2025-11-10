package com.example.arkanoid1;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class Item {
    private double x, y;
    private double dy = 2.8;
    private boolean active = true;
    private String effect; // hiệu ứng thật sẽ kích hoạt
    private String type;   // loại hiển thị (powerItem / secretBox / health)
    private Image img;

    public Item(double x, double y, String type) {
        this.x = x;
        this.y = y;
        this.type = type;
        this.effect = generateEffect(type); // tạo hiệu ứng ẩn phù hợp

        try {
            switch (type) {
                case "health" -> img = new Image(getClass().getResource("/com/example/arkanoid1/images/healthItem.gif").toExternalForm());
                case "powerItem" -> img = new Image(getClass().getResource("/com/example/arkanoid1/images/powerItem.gif").toExternalForm());
                case "bombItem" -> {
                    img = new Image(getClass().getResource("/com/example/arkanoid1/images/bombItem.gif").toExternalForm());
                    this.dy = 3.8;   // 💣 rơi nhanh hơn
                }
                case "secretBox" -> img = new Image(getClass().getResource("/com/example/arkanoid1/images/secretBox.gif").toExternalForm());
                default -> img = null;
            }
        } catch (Exception e) {
            System.out.println("⚠ Không tìm thấy ảnh cho item: " + type);
        }
    }

    /** Random hiệu ứng ẩn dựa trên loại item */
    private String generateEffect(String type) {
        switch (type) {
            case "powerItem" -> {
                String[] options = {"x2Paddle", "x2SpeedPoint", "shooting", "balls"};
                return options[(int)(Math.random() * options.length)];
            }
            case "secretBox" -> {
                String[] options = {"halfPaddle", "minusHealth", "shooting", "balls", "x2Paddle"};
                return options[(int)(Math.random() * options.length)];
            }
            case "bombItem" -> {
                return "bomb";
            }
            default -> {
                return "health";
            }
        }
    }

    public void update() {
        if (active) y += dy;
    }

    public void render(GraphicsContext gc) {
        if (!active) return;

        double size = type.equals("bombItem") ? 36 : 24; // 💣 bom to hơn rõ rệt
        double half = size / 2;

        if (img != null) {
            gc.drawImage(img, x - half, y - half, size, size);
        } else {
            gc.setFill(type.equals("bombItem") ? Color.RED : Color.LIGHTBLUE);
            gc.fillOval(x - half, y - half, size, size);
        }
    }
    public boolean intersects(double px, double py, double pw, double ph) {
        return active && x + 12 > px && x - 12 < px + pw && y + 12 > py && y - 12 < py + ph;
    }

    public void deactivate() { active = false; }
    public boolean isActive() { return active; }
    public double getY() { return y; }
    public String getEffect() { return effect; }
}
