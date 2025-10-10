//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.example.arkanoid;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class StarParticle {
    private double x;
    private double y;
    private double size;
    private double brightness;
    private double maxBrightness;
    private boolean isTwinkling;

    public StarParticle(double sceneWidth, double sceneHeight) {
        this.x = Math.random() * sceneWidth;
        this.y = Math.random() * sceneHeight;
        this.size = Math.random() * (double)1.5F + (double)0.5F;
        this.maxBrightness = Math.random() * 0.8 + 0.2;
        this.brightness = this.maxBrightness;
        this.isTwinkling = false;
    }

    public void twinkle() {
        if (!this.isTwinkling) {
            this.isTwinkling = true;
            this.brightness = this.maxBrightness;
        }

    }

    public void draw(GraphicsContext gc) {
        if (this.isTwinkling) {
            this.brightness -= 0.1;
            if (this.brightness <= (double)0.0F) {
                this.brightness = (double)0.0F;
                this.isTwinkling = false;
            }
        }

        Color starColor = Color.rgb(255, 255, 255, this.brightness);
        gc.setFill(starColor);
        gc.fillOval(this.x, this.y, this.size, this.size);
        if (this.size > 1.2) {
            gc.setFill(Color.rgb(255, 255, 255, this.brightness * 0.3));
            gc.fillOval(this.x - (double)1.0F, this.y - (double)1.0F, this.size + (double)2.0F, this.size + (double)2.0F);
        }

    }
}
