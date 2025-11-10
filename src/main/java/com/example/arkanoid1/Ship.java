package com.example.arkanoid1;

public class Ship {
    public double x;
    public double y;
    public String shipType;
    public int lives;

    public Ship(double x, double y, String shipType, int lives) {
        this.x = x;
        this.y = y;
        this.shipType = shipType;
        this.lives = lives;
    }
}

