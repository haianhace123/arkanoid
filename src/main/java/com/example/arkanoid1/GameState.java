package com.example.arkanoid1;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class GameState implements Serializable {
    public int score;
    public int round;
    public double paddleX;
    public double paddleScale;
    public int health;
    public double ballX;
    public double ballY;
    public double ballXSpeed;
    public double ballYSpeed;
    public boolean ballReleased;
    public long expandEndTime;
    public boolean isPaddleExpanded;
    public List<WallData> walls = new ArrayList<>();

    public static class WallData implements Serializable {
        public double x;
        public double y;
        public String wallType;
        public int health;

        public WallData(double x, double y, String wallType, int health) {
            this.x = x;
            this.y = y;
            this.wallType = wallType;
            this.health = health;
        }
    }
}