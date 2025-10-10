//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.example.arkanoid;

import java.util.HashMap;
import javafx.scene.paint.Color;

public class Wall {
    public final double width = (double)40.0F;
    public final double height = (double)20.0F;
    public double x;
    public double y;
    public String wallType;
    public int health;
    public int scoreValue;
    public boolean isRemoved;
    public boolean isExploding;
    public int explosionFrame;
    private static HashMap<String, Color> colorMap = new HashMap();
    private static HashMap<String, String> spriteMap = new HashMap();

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
            this.scoreValue = 30;
        }

        this.isRemoved = false;
    }

    public Color getColor() {
        return (Color)colorMap.getOrDefault(this.wallType.toLowerCase(), Color.WHITE);
    }

    public String getShipDescription() {
        return (String)spriteMap.getOrDefault(this.wallType.toLowerCase(), "Tàu Địch");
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
        return (double)40.0F;
    }

    public double getHeight() {
        return (double)20.0F;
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
