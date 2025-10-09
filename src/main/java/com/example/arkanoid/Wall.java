//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.example.arkanoid;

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

    public Wall(double x, double y, String wallType, int roundNumber) {
        this.x = x;
        this.y = y;
        this.wallType = wallType;
        this.health = 1;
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
        } else if (wallType.equals("BEIGE")) {
            this.scoreValue = 25;
        }else if (wallType.equals("obsidian")) {
            this.scoreValue = 20;
        } else if( wallType.equals("gray")) {
            this.scoreValue = 15;
        }

        this.isRemoved = false;
    }

    public Color getColor() {
        switch (this.wallType.toLowerCase()) {
            case "red" -> {
                return Color.RED;
            }
            case "orange" -> {
                return Color.ORANGE;
            }
            case "yellow" -> {
                return Color.YELLOW;
            }
            case "green" -> {
                return Color.GREEN;
            }
            case "blue" -> {
                return Color.BLUE;
            }
            case "pink" -> {
                return Color.PINK;
            }
            case "silver" -> {
                return Color.SILVER;
            }
            case "black" -> {
                return Color.BLACK;
            }
            case "beige" -> {
                return Color.BEIGE;
            }
            case "obsidian" -> {
                return Color.web("#0B0B16"); // Dark shade for obsidian
            }
            case "gray" -> {
                return Color.web("#A0A0A0");
            }
            default -> {
                return Color.WHITE;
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
}
