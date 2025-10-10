//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.example.arkanoid;

import java.util.Objects;

public class Ball {
    public double x;
    public double y;
    public double xSpeed;
    public double ySpeed;
    public double radius;
    public boolean isRemoved;

    public Ball(double x, double y, double xSpeed, double ySpeed) {
        this.x = x;
        this.y = y;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
        this.radius = (double)5.0F;
        this.isRemoved = false;
    }

    public void checkCollisionWithShip(Rect shipRect) {
        double ballLeft = this.x - this.radius;
        double ballRight = this.x + this.radius;
        double ballTop = this.y - this.radius;
        double ballBottom = this.y + this.radius;
        double shipLeft = shipRect.getX();
        double shipRight = shipRect.getX() + shipRect.getWidth();
        double shipTop = shipRect.getY();
        double shipBottom = shipRect.getY() + shipRect.getHeight();
        if (ballBottom >= shipTop && ballTop <= shipBottom && ballRight >= shipLeft && ballLeft <= shipRight) {
            double overlapLeft = ballRight - shipLeft;
            double overlapRight = shipRight - ballLeft;
            double overlapTop = ballBottom - shipTop;
            double overlapBottom = shipBottom - ballTop;
            double minOverlap = Math.min(Math.min(overlapLeft, overlapRight), Math.min(overlapTop, overlapBottom));
            if (minOverlap == overlapTop) {
                this.y = shipTop - this.radius - (double)1.0F;
                double hitPosition = (this.x - shipRect.getX()) / shipRect.getWidth();
                double angle = (hitPosition - (double)0.5F) * Math.toRadians((double)150.0F);
                double speed = Math.sqrt(this.xSpeed * this.xSpeed + this.ySpeed * this.ySpeed);
                this.xSpeed = speed * Math.sin(angle);
                this.ySpeed = -speed * Math.cos(angle);
            } else if (minOverlap == overlapBottom) {
                this.y = shipBottom + this.radius + (double)1.0F;
                this.ySpeed = Math.abs(this.ySpeed);
            } else if (minOverlap == overlapLeft) {
                this.x = shipLeft - this.radius - (double)1.0F;
                this.xSpeed = -Math.abs(this.xSpeed);
            } else if (minOverlap == overlapRight) {
                this.x = shipRight + this.radius + (double)1.0F;
                this.xSpeed = Math.abs(this.xSpeed);
            }
        }

    }

    public void checkCollisionWithWall(Wall wall) {
        if (!wall.isRemoved) {
            double ballLeft = this.x - this.radius;
            double ballRight = this.x + this.radius;
            double ballTop = this.y - this.radius;
            double ballBottom = this.y + this.radius;
            double wallLeft = wall.x;
            double var10000 = wall.x;
            Objects.requireNonNull(wall);
            double wallRight = var10000 + (double)40.0F;
            double wallTop = wall.y;
            var10000 = wall.y;
            Objects.requireNonNull(wall);
            double wallBottom = var10000 + (double)20.0F;
            if (ballRight >= wallLeft && ballLeft <= wallRight && ballBottom >= wallTop && ballTop <= wallBottom) {
                double overlapLeft = ballRight - wallLeft;
                double overlapRight = wallRight - ballLeft;
                double overlapTop = ballBottom - wallTop;
                double overlapBottom = wallBottom - ballTop;
                double minOverlap = Math.min(Math.min(overlapLeft, overlapRight), Math.min(overlapTop, overlapBottom));
                if (minOverlap == overlapTop) {
                    this.y = wallTop - this.radius - (double)0.5F;
                    this.ySpeed = -Math.abs(this.ySpeed);
                    --wall.health;
                } else if (minOverlap == overlapBottom) {
                    this.y = wallBottom + this.radius + (double)0.5F;
                    this.ySpeed = Math.abs(this.ySpeed);
                    --wall.health;
                } else if (minOverlap == overlapLeft) {
                    this.x = wallLeft - this.radius - (double)0.5F;
                    this.xSpeed = -Math.abs(this.xSpeed);
                    --wall.health;
                } else if (minOverlap == overlapRight) {
                    this.x = wallRight + this.radius + (double)0.5F;
                    this.xSpeed = Math.abs(this.xSpeed);
                    --wall.health;
                }

                if (wall.health <= 0) {
                    wall.isRemoved = true;
                }
            }

        }
    }

    public void checkCollisionWithBoundaries(double left, double right, double top, double bottom) {
        if (this.x - this.radius <= left) {
            this.x = left + this.radius;
            this.xSpeed = Math.abs(this.xSpeed);
        } else if (this.x + this.radius >= right) {
            this.x = right - this.radius;
            this.xSpeed = -Math.abs(this.xSpeed);
        }

        if (this.y - this.radius <= top) {
            this.y = top + this.radius;
            this.ySpeed = Math.abs(this.ySpeed);
        }

        if (this.y + this.radius >= bottom) {
            this.isRemoved = true;
        }

    }

    public void update() {
        this.x += this.xSpeed;
        this.y += this.ySpeed;
    }
}
