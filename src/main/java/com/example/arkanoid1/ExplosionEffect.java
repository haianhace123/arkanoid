package com.example.arkanoid1;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class ExplosionEffect {
    private double x;
    private double y;
    private int frame;
    private boolean finished;

    public ExplosionEffect(double x, double y) {
        this.x = x;
        this.y = y;
        this.frame = 0;
        this.finished = false;
    }

    public void update() {
        ++this.frame;
        if (this.frame > 15) {
            this.finished = true;
        }
    }

    public void draw(GraphicsContext gc) {
        if (!this.finished) {
            double size = this.frame * 2;
            double alpha = 1.0 - (double) this.frame / 15.0;

            gc.setFill(Color.rgb(255, 165, 0, alpha * 0.5));
            gc.fillOval(this.x - size, this.y - size, size * 2.0, size * 2.0);

            gc.setFill(Color.rgb(255, 255, 0, alpha * 0.7));
            gc.fillOval(this.x - size / 2.0, this.y - size / 2.0, size, size);

            gc.setFill(Color.rgb(255, 255, 255, alpha));
            gc.fillOval(this.x - size / 4.0, this.y - size / 4.0, size / 2.0, size / 2.0);
        }
    }

    public boolean isFinished() {
        return this.finished;
    }
}