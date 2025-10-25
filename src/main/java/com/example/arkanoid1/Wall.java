package com.example.arkanoid1;

import java.util.HashMap;
import javafx.scene.paint.Color;

public class Wall {
    public final double width = 40.0;
    public final double height = 20.0;
    public double x;
    public double y;
    public String wallType;
    public int health;
    public int scoreValue;
    public boolean isRemoved;
    public boolean isExploding;
    public int explosionFrame;
    private static HashMap<String, Color> colorMap = new HashMap();

    public Wall(double x, double y, String wallType, int roundNumber) {
        this.x = x;
        this.y = y;
        this.wallType = wallType;
        this.health = 1;
        this.isExploding = false;
        this.explosionFrame = 0;
        if (wallType.equals("red")) {
            this.scoreValue = 100;
        } else if (wallType.equals("orange")) {
            this.scoreValue = 80;
        } else if (wallType.equals("yellow")) {
            this.scoreValue = 70;
        } else if (wallType.equals("green")) {
            this.scoreValue = 60;
        } else if (wallType.equals("blue")) {
            this.scoreValue = 50;
        } else if (wallType.equals("pink")) {
            this.scoreValue = 40;
        } else if (wallType.equals("silver")) {
            this.scoreValue = 50 * roundNumber;
            this.health = 2;
        } else if (wallType.equals("black")) {
            this.scoreValue = 100 * roundNumber;
            this.health = 3; 
        }

        this.isRemoved = false;
    }

    public Color getColor() {
        return colorMap.getOrDefault(this.wallType.toLowerCase(), Color.WHITE);
    }

    public void startExplosion() {
        this.isExploding = true;
        this.explosionFrame = 0;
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
        return 40.0;
    }

    public double getHeight() {
        return 20.0;
    }

    static {
        colorMap.put("red", Color.RED);
        colorMap.put("orange", Color.ORANGE);
        colorMap.put("yellow", Color.YELLOW);
        colorMap.put("green", Color.GREEN);
        colorMap.put("blue", Color.BLUE);
        colorMap.put("pink", Color.PINK);
        colorMap.put("silver", Color.SILVER);
        colorMap.put("black", Color.BLACK);
    }
}