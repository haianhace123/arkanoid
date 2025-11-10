package com.example.arkanoid1;

import java.util.Objects;

public class Ball {
    public double x;
    public double y;
    public double prevX;
    public double prevY;
    public double xSpeed;
    public double ySpeed;
    public double radius;
    public boolean isRemoved;

    public Ball(double x, double y, double xSpeed, double ySpeed) {
        this.x = x;
        this.y = y;
        this.prevX = x;
        this.prevY = y;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
        this.radius = 5.0;
        this.isRemoved = false;
    }


    public boolean checkCollisionWithWall(Wall wall) {
        if (wall.isRemoved || wall.isExploding) {
            return false;
        }

        return checkContinuousCollision(wall.x, wall.y, wall.getWidth(), wall.getHeight(), true);
    }

    public boolean checkCollisionWithBoss(Boss boss) {
        if (boss == null || boss.isRemoved) return false;

        boolean collided = checkContinuousCollision(boss.x, boss.y, boss.width, boss.height, true);
        if (collided) {
            boss.takeDamage(1);
        }
        return collided;
    }

    public void checkCollisionWithShip(Rect shipRect) {
        if (this.isRemoved) return;

        boolean collided = checkContinuousCollision(
                shipRect.getX(),
                shipRect.getY(),
                shipRect.getWidth(),
                shipRect.getHeight(),
                true
        );

        if (collided) {
            double paddleCenterX = shipRect.getX() + shipRect.getWidth() / 2;
            double paddleCenterY = shipRect.getY() + shipRect.getHeight() / 2;

            double hitPosition = (this.x - shipRect.getX()) / shipRect.getWidth();
            hitPosition = Math.max(0.05, Math.min(0.95, hitPosition));

            double angle = (hitPosition - 0.5) * Math.toRadians(150.0);

            double currentSpeed = Math.sqrt(this.xSpeed * this.xSpeed + this.ySpeed * this.ySpeed);
            this.xSpeed = currentSpeed * Math.sin(angle);
            this.ySpeed = -currentSpeed * Math.cos(angle);

            double offset = this.radius * 0.5;
            this.x += (this.xSpeed > 0 ? offset : -offset);
            this.y += (this.ySpeed > 0 ? offset : -offset);

        }
    }
    public boolean checkSideCollisionWithPaddle(Rect paddleRect) {
        if (this.isRemoved) return false;

        double paddleLeft = paddleRect.getX();
        double paddleRight = paddleRect.getX() + paddleRect.getWidth();
        double paddleTop = paddleRect.getY();
        double paddleBottom = paddleRect.getY() + paddleRect.getHeight();

        boolean leftCollision = checkContinuousCollision(
                paddleLeft - this.radius, paddleTop, this.radius, paddleRect.getHeight(), true
        );

        boolean rightCollision = checkContinuousCollision(
                paddleRight, paddleTop, this.radius, paddleRect.getHeight(), true
        );

        return leftCollision || rightCollision;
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

    private boolean checkContinuousCollision(double rectX, double rectY, double rectWidth, double rectHeight, boolean isSolid) {
        double dx = this.x - this.prevX;
        double dy = this.y - this.prevY;
        double expandedLeft = rectX - this.radius;
        double expandedRight = rectX + rectWidth + this.radius;
        double expandedTop = rectY - this.radius;
        double expandedBottom = rectY + rectHeight + this.radius;
        double tEntryX, tExitX, tEntryY, tExitY;

        if (dx > 0) {
            tEntryX = (expandedLeft - this.prevX) / dx;
            tExitX = (expandedRight - this.prevX) / dx;
        } else if (dx < 0) {
            tEntryX = (expandedRight - this.prevX) / dx;
            tExitX = (expandedLeft - this.prevX) / dx;
        } else {
            tEntryX = Double.NEGATIVE_INFINITY;
            tExitX = Double.POSITIVE_INFINITY;
        }

        if (dy > 0) {
            tEntryY = (expandedTop - this.prevY) / dy;
            tExitY = (expandedBottom - this.prevY) / dy;
        } else if (dy < 0) {
            tEntryY = (expandedBottom - this.prevY) / dy;
            tExitY = (expandedTop - this.prevY) / dy;
        } else {
            tEntryY = Double.NEGATIVE_INFINITY;
            tExitY = Double.POSITIVE_INFINITY;
        }

        double tEntry = Math.max(tEntryX, tEntryY);
        double tExit = Math.min(tExitX, tExitY);

        if (tEntry > tExit || tEntry < 0 || tEntry > 1) {
            return false;
        }

        double collisionX = this.prevX + dx * tEntry;
        double collisionY = this.prevY + dy * tEntry;

        double normalX = 0, normalY = 0;

        double overlapLeft = Math.abs(collisionX - expandedLeft);
        double overlapRight = Math.abs(collisionX - expandedRight);
        double overlapTop = Math.abs(collisionY - expandedTop);
        double overlapBottom = Math.abs(collisionY - expandedBottom);
        double minOverlap = Math.min(Math.min(overlapLeft, overlapRight),
                Math.min(overlapTop, overlapBottom));

        if (minOverlap == overlapLeft) {
            normalX = -1;
        } else if (minOverlap == overlapRight) {
            normalX = 1;
        } else if (minOverlap == overlapTop) {
            normalY = -1;
        } else if (minOverlap == overlapBottom) {
            normalY = 1;
        }

        this.x = collisionX;
        this.y = collisionY;

        if (isSolid) {
            handleSolidCollisionResponse(normalX, normalY);
        }

        return true;
    }

    private void handleSolidCollisionResponse(double normalX, double normalY) {
        double dotProduct = this.xSpeed * normalX + this.ySpeed * normalY;

        this.xSpeed = this.xSpeed - 2 * dotProduct * normalX;
        this.ySpeed = this.ySpeed - 2 * dotProduct * normalY;
        this.x += normalX * 0.1;
        this.y += normalY * 0.1;
    }

    public void update() {
        this.prevX = this.x;
        this.prevY = this.y;
        this.x += this.xSpeed;
        this.y += this.ySpeed;
    }
}
