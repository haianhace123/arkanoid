package com.example.arkanoid1;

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
        if (boss == null || boss.isRemoved) {
            return false;
        }

        boolean collided = checkContinuousCollision(boss.x, boss.y, boss.width, boss.height, true);
        if (collided) {
            boss.takeDamage(1);
        }
        return collided;
    }

    public void checkCollisionWithShip(Rect shipRect) {
        if (this.isRemoved) {
            return;
        }

        boolean collided = checkContinuousCollision(
                shipRect.getX(),
                shipRect.getY(),
                shipRect.getWidth(),
                shipRect.getHeight(),
                true
        );

        if (collided) {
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
        if (this.isRemoved) {
            return false;
        }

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

    private boolean checkContinuousCollision(double rectX, double rectY, double rectWidth,
                                             double rectHeight, boolean isSolid) {
        double dx = this.x - this.prevX;
        double dy = this.y - this.prevY;
        double expandedLeft = rectX - this.radius;
        double expandedRight = rectX + rectWidth + this.radius;
        double expandedTop = rectY - this.radius;
        double expandedBottom = rectY + rectHeight + this.radius;

        double tEntryX = calculateEntryTime(dx, expandedLeft, expandedRight, this.prevX);
        double tExitX = calculateExitTime(dx, expandedLeft, expandedRight, this.prevX);
        double tEntryY = calculateEntryTime(dy, expandedTop, expandedBottom, this.prevY);
        double tExitY = calculateExitTime(dy, expandedTop, expandedBottom, this.prevY);

        double tEntry = Math.max(tEntryX, tEntryY);
        double tExit = Math.min(tExitX, tExitY);

        if (tEntry > tExit || tEntry < 0 || tEntry > 1) {
            return false;
        }

        double collisionX = this.prevX + dx * tEntry;
        double collisionY = this.prevY + dy * tEntry;

        double[] normal = calculateCollisionNormal(collisionX, collisionY,
                expandedLeft, expandedRight,
                expandedTop, expandedBottom);

        this.x = collisionX;
        this.y = collisionY;

        if (isSolid) {
            handleSolidCollisionResponse(normal[0], normal[1]);
        }

        return true;
    }

    private double calculateEntryTime(double delta, double expandedMin, double expandedMax, double prevPos) {
        if (delta > 0) {
            return (expandedMin - prevPos) / delta;
        } else if (delta < 0) {
            return (expandedMax - prevPos) / delta;
        } else {
            return Double.NEGATIVE_INFINITY;
        }
    }

    private double calculateExitTime(double delta, double expandedMin, double expandedMax, double prevPos) {
        if (delta > 0) {
            return (expandedMax - prevPos) / delta;
        } else if (delta < 0) {
            return (expandedMin - prevPos) / delta;
        } else {
            return Double.POSITIVE_INFINITY;
        }
    }

    private double[] calculateCollisionNormal(double collisionX, double collisionY,
                                              double expandedLeft, double expandedRight,
                                              double expandedTop, double expandedBottom) {
        double overlapLeft = Math.abs(collisionX - expandedLeft);
        double overlapRight = Math.abs(collisionX - expandedRight);
        double overlapTop = Math.abs(collisionY - expandedTop);
        double overlapBottom = Math.abs(collisionY - expandedBottom);

        double minOverlap = Math.min(Math.min(overlapLeft, overlapRight),
                Math.min(overlapTop, overlapBottom));

        double normalX = 0;
        double normalY = 0;

        if (minOverlap == overlapLeft) {
            normalX = -1;
        } else if (minOverlap == overlapRight) {
            normalX = 1;
        } else if (minOverlap == overlapTop) {
            normalY = -1;
        } else if (minOverlap == overlapBottom) {
            normalY = 1;
        }

        return new double[]{normalX, normalY};
    }

    private static final double MIN_ANGLE = Math.toRadians(15);

    public void handleSolidCollisionResponse(double normalX, double normalY) {
        double dotProduct = this.xSpeed * normalX + this.ySpeed * normalY;

        this.xSpeed = this.xSpeed - 2 * dotProduct * normalX;
        this.ySpeed = this.ySpeed - 2 * dotProduct * normalY;
        ensureMinimumAngle();

        this.x += normalX * 0.1;
        this.y += normalY * 0.1;
    }

    private void ensureMinimumAngle() {
        double currentSpeed = Math.sqrt(this.xSpeed * this.xSpeed + this.ySpeed * this.ySpeed);
        double currentAngle = Math.atan2(Math.abs(this.ySpeed), Math.abs(this.xSpeed));

        if (currentAngle < MIN_ANGLE) {
            double newAngle = MIN_ANGLE;

            if (this.xSpeed >= 0) {
                this.xSpeed = currentSpeed * Math.cos(newAngle);
            } else {
                this.xSpeed = -currentSpeed * Math.cos(newAngle);
            }

            if (this.ySpeed >= 0) {
                this.ySpeed = currentSpeed * Math.sin(newAngle);
            } else {
                this.ySpeed = -currentSpeed * Math.sin(newAngle);
            }
        }

        // Đảm bảo tốc độ không bị thay đổi
        double actualSpeed = Math.sqrt(this.xSpeed * this.xSpeed + this.ySpeed * this.ySpeed);
        if (actualSpeed > 0) {
            double speedFactor = currentSpeed / actualSpeed;
            this.xSpeed *= speedFactor;
            this.ySpeed *= speedFactor;
        }
    }

    public void update() {
        this.prevX = this.x;
        this.prevY = this.y;
        this.x += this.xSpeed;
        this.y += this.ySpeed;
    }
}