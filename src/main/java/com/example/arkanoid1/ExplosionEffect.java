//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.example.arkanoid;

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
            double size = (double)(this.frame * 2);
            double alpha = (double)1.0F - (double)this.frame / (double)15.0F;
            gc.setFill(Color.rgb(255, 165, 0, alpha * (double)0.5F));
            gc.fillOval(this.x - size, this.y - size, size * (double)2.0F, size * (double)2.0F);
            gc.setFill(Color.rgb(255, 255, 0, alpha * 0.7));
            gc.fillOval(this.x - size / (double)2.0F, this.y - size / (double)2.0F, size, size);
            gc.setFill(Color.rgb(255, 255, 255, alpha));
            gc.fillOval(this.x - size / (double)4.0F, this.y - size / (double)4.0F, size / (double)2.0F, size / (double)2.0F);
        }
    }

    public boolean isFinished() {
        return this.finished;
    }
}
