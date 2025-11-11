package com.example.arkanoid1;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import java.util.Objects;

public class Boss {
    public double x, y;
    public double width, height;
    public ImageView bossView;
    public boolean isRemoved = false;
    public boolean isExploding = false;
    public int explosionFrame = 0;
    public int hp;
    public long lastHitTime = 0;
    public static final long HIT_COOLDOWN_MS = 150;
    public final int scoreValue = 5000;

    public Boss(double x, double y, double width, double height, int hp, String gifPath) {
        this.x = x; this.y = y;
        this.width = width; this.height = height;
        this.hp = hp;
        loadGif(gifPath);
        if (bossView != null) {
            bossView.setLayoutX(x);
            bossView.setLayoutY(y);
        }
    }

    private void loadGif(String path) {
        try {
            Image bossImage = new Image(Objects.requireNonNull(getClass().getResource(path)).toExternalForm());
            bossView = new ImageView(bossImage);
            bossView.setFitWidth(width);
            bossView.setFitHeight(height);
            bossView.setLayoutX(x);
            bossView.setLayoutY(y);
        } catch (Exception e) {
            System.out.println("⚠ Không thể tải GIF boss: " + e.getMessage());
        }
    }

    public void takeDamage(int dmg) {
        long now = System.currentTimeMillis();
        if (now - lastHitTime < HIT_COOLDOWN_MS) return;

        hp -= dmg;
        lastHitTime = now;

        if (hp <= 0) {
            hp = 0;
            isRemoved = true;

            if (bossView.getParent() != null) {
                ((Pane) bossView.getParent()).getChildren().remove(bossView);
            }
        }
    }

    private void startExplosion(Pane parent) {
        isExploding = true;
        explosionFrame = 0;
        if (bossView != null && bossView.getParent() == parent) {
            parent.getChildren().remove(bossView);
        }
    }

    public void updateExplosion() {
        if (!isExploding) return;
        explosionFrame++;
        if (explosionFrame > 10) {
            isRemoved = true;
        }
    }
    public boolean isDead() {
        return this.hp <= 0;
    }

    public int getValue() {
        return this.scoreValue;
    }

}

