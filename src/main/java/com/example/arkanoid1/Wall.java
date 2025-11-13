package com.example.arkanoid1;

import javafx.scene.image.Image;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.HashMap;

public class Wall {
    public final double width = 44.0;
    public final double height = 20.0;
    public double x;
    public double y;
    public String wallType;
    public int health;
    public int maxHealth;
    public int scoreValue;
    public boolean isRemoved;
    public boolean isExploding;
    public int explosionFrame;
    private Image[] frames;
    private static HashMap<String, Image[]> imageFrames = new HashMap<>();

    public Wall(double x, double y, String wallType, int roundNumber) {
        this.x = x;
        this.y = y;
        this.wallType = wallType;
        this.maxHealth = 4;
        this.health = this.maxHealth;
        this.scoreValue = calculateScoreValue(wallType);
        this.isExploding = false;
        this.explosionFrame = 0;
        this.isRemoved = false;

        loadImages();
        this.frames = imageFrames.get(wallType);
        if (this.frames == null) {
            System.out.println("Không tìm thấy frames cho: " + wallType);
            this.frames = imageFrames.get("gray");
        }
    }

    private int calculateScoreValue(String wallType) {
        return switch (wallType) {
            case "red" -> 100;
            case "blue" -> 80;
            case "green" -> 70;
            case "yellow" -> 60;
            case "orange" -> 90;
            case "pink" -> 85;
            case "silver" -> 110;
            case "black" -> 120;
            case "gray" -> 50;
            default -> 50;
        };
    }

    private void loadImages() {
        if (imageFrames.isEmpty()) {
            String[] colors = {"red", "blue", "green", "yellow", "orange", "pink", "silver", "black", "gray"};

            for (String color : colors) {
                try {
                    Image[] frames = new Image[4];
                    for (int i = 0; i < 4; i++) {
                        String frameNumber = (i + 1) + "";
                        String imagePath = "/com/example/arkanoid1/images/" + color + "-frame" + frameNumber + ".png";
                        frames[i] = new Image(getClass().getResource(imagePath).toExternalForm(),
                                width, height, false, true);
                    }
                    imageFrames.put(color, frames);
                } catch (Exception e) {
                    System.out.println("Không thể tải ảnh cho: " + color);
                    Image[] frames = createDefaultFrames(color);
                    imageFrames.put(color, frames);
                }
            }
        }
    }

    private Image[] createDefaultFrames(String color) {
        Image[] frames = new Image[4];
        for (int i = 0; i < 4; i++) {
            frames[i] = createDefaultImage(color, i + 1);
        }
        return frames;
    }

    private Image createDefaultImage(String color, int frame) {
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        Color baseColor = getBaseColor(color);
        double brightness = 1.0 - (frame - 1) * 0.2;
        Color bgColor = Color.color(
                baseColor.getRed() * brightness,
                baseColor.getGreen() * brightness,
                baseColor.getBlue() * brightness
        );

        gc.setFill(bgColor);
        gc.fillRect(0, 0, width, height);
        gc.setStroke(Color.BLACK);
        gc.strokeRect(0, 0, width, height);

        gc.setFill(Color.WHITE);
        gc.fillText(frame + "", width / 2 - 5, height / 2 + 5);

        return canvas.snapshot(null, null);
    }

    private Color getBaseColor(String color) {
        return switch (color) {
            case "red" -> Color.RED;
            case "blue" -> Color.BLUE;
            case "green" -> Color.GREEN;
            case "yellow" -> Color.YELLOW;
            case "orange" -> Color.ORANGE;
            case "pink" -> Color.PINK;
            case "silver" -> Color.SILVER;
            case "black" -> Color.BLACK;
            case "gray" -> Color.GRAY;
            case "white" -> Color.WHITE;
            default -> Color.GRAY;
        };
    }

    public Image getCurrentFrame() {
        if (frames == null || isRemoved) {
            return null;
        }
        int frameIndex = Math.max(0, Math.min(maxHealth - health, frames.length - 1));
        return frames[frameIndex];
    }

    public void takeDamage() {
        if (health > 0 && !isExploding && !isRemoved) {
            health--;
            if (health <= 0) {
                startExplosion();
            }
        }
    }

    public void startExplosion() {
        if (!isExploding) {
            this.isExploding = true;
            this.explosionFrame = 0;
        }
    }

    public void updateExplosion() {
        if (this.isExploding) {
            ++this.explosionFrame;
            if (this.explosionFrame > 10) {
                this.isRemoved = true;
            }
        }
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}