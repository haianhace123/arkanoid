package com.example.arkanoid1;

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
        this.radius = 5.0;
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

        if (ballBottom >= shipTop && ballTop <= shipBottom &&
                ballRight >= shipLeft && ballLeft <= shipRight) {

            double overlapLeft = ballRight - shipLeft;
            double overlapRight = shipRight - ballLeft;
            double overlapTop = ballBottom - shipTop;
            double overlapBottom = shipBottom - ballTop;

            double minOverlap = Math.min(Math.min(overlapLeft, overlapRight),
                    Math.min(overlapTop, overlapBottom));

            boolean fromTop = this.ySpeed > 0 && overlapTop < overlapBottom;
            boolean fromBottom = this.ySpeed < 0 && overlapBottom < overlapTop;
            boolean fromLeft = this.xSpeed > 0 && overlapLeft < overlapRight;
            boolean fromRight = this.xSpeed < 0 && overlapRight < overlapLeft;

            if (minOverlap == overlapTop && fromTop) {
                this.y = shipTop - this.radius - 0.5;
                double hitPosition = (this.x - shipRect.getX()) / shipRect.getWidth();
                hitPosition = Math.max(0.05, Math.min(0.95, hitPosition));

                double angle = (hitPosition - 0.5) * Math.toRadians(150.0);
                double speed = Math.sqrt(this.xSpeed * this.xSpeed + this.ySpeed * this.ySpeed);
                speed = Math.max(speed, 8.0);

                this.xSpeed = speed * Math.sin(angle);
                this.ySpeed = -speed * Math.cos(angle);

            } else if (minOverlap == overlapBottom && fromBottom) {
                this.y = shipBottom + this.radius + 0.5;
                this.ySpeed = Math.abs(this.ySpeed);

            } else if (minOverlap == overlapLeft && fromLeft) {
                this.x = shipLeft - this.radius - 0.5;
                this.xSpeed = -Math.abs(this.xSpeed);

            } else if (minOverlap == overlapRight && fromRight) {
                this.x = shipRight + this.radius + 0.5;
                this.xSpeed = Math.abs(this.xSpeed);

            } else {
                if (fromTop || this.ySpeed > 0) {
                    this.y = shipTop - this.radius - 0.5;
                    this.ySpeed = -Math.abs(this.ySpeed);
                } else if (fromBottom || this.ySpeed < 0) {
                    this.y = shipBottom + this.radius + 0.5;
                    this.ySpeed = Math.abs(this.ySpeed);
                }
            }
        }
    }

    /**
     * Kiểm tra va chạm với gạch - TRẢ VỀ true nếu có va chạm
     * KHÔNG gọi takeDamage() ở đây nữa
     */
    public boolean checkCollisionWithWall(Wall wall) {
        if (wall.isRemoved || wall.isExploding) {
            return false;
        }

        double ballLeft = this.x - this.radius;
        double ballRight = this.x + this.radius;
        double ballTop = this.y - this.radius;
        double ballBottom = this.y + this.radius;
        double wallLeft = wall.x;
        double wallRight = wall.x + wall.getWidth();
        double wallTop = wall.y;
        double wallBottom = wall.y + wall.getHeight();

        if (ballRight < wallLeft || ballLeft > wallRight ||
                ballBottom < wallTop || ballTop > wallBottom) {
            return false;
        }

        double overlapLeft = ballRight - wallLeft;
        double overlapRight = wallRight - ballLeft;
        double overlapTop = ballBottom - wallTop;
        double overlapBottom = wallBottom - ballTop;

        double minOverlap = Math.min(Math.min(overlapLeft, overlapRight),
                Math.min(overlapTop, overlapBottom));


        boolean collisionHandled = false;

        if (minOverlap == overlapTop && overlapTop > 0) {
            this.y = wallTop - this.radius - 0.5;
            this.ySpeed = -Math.abs(this.ySpeed);
            collisionHandled = true;
        } else if (minOverlap == overlapBottom && overlapBottom > 0) {
            this.y = wallBottom + this.radius + 0.5;
            this.ySpeed = Math.abs(this.ySpeed);
            collisionHandled = true;
        } else if (minOverlap == overlapLeft && overlapLeft > 0) {
            this.x = wallLeft - this.radius - 0.5;
            this.xSpeed = -Math.abs(this.xSpeed);
            collisionHandled = true;
        } else if (minOverlap == overlapRight && overlapRight > 0) {
            this.x = wallRight + this.radius + 0.5;
            this.xSpeed = Math.abs(this.xSpeed);
            collisionHandled = true;
        }

        return collisionHandled;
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