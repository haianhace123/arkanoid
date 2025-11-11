package com.example.arkanoid1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BulletTest {

    @Test
    void testBulletMovesUp() {
        Bullet bullet = new Bullet(100, 300);
        double oldY = bullet.y;
        bullet.update();
        assertTrue(bullet.y < oldY, "Đạn phải bay lên (tọa độ Y giảm)");
    }

    @Test
    void testBulletDeactivatesWhenOffScreen() {
        Bullet bullet = new Bullet(50, 5);
        // Bay vài frame để ra khỏi màn hình
        for (int i = 0; i < 10; i++) bullet.update();
        assertFalse(bullet.active, "Đạn phải tắt khi bay ra ngoài màn hình");
    }

    @Test
    void testIntersectsWallTrue() {
        Bullet bullet = new Bullet(100, 100);
        Wall wall = new Wall(95, 95, "red", 1); // vùng bao trùm viên đạn
        wall.isRemoved = false;
        wall.isExploding = false;

        assertTrue(bullet.intersects(wall), "Đạn nằm trong vùng tường → phải va chạm");
    }

    @Test
    void testIntersectsWallFalse() {
        Bullet bullet = new Bullet(0, 0);
        Wall wall = new Wall(200, 200, "red", 1);
        wall.isRemoved = false;

        assertFalse(bullet.intersects(wall), "Đạn ở xa tường → không va chạm");
    }

    @Test
    void testInactiveBulletDoesNotMove() {
        Bullet bullet = new Bullet(100, 300);
        bullet.active = false;
        double oldY = bullet.y;
        bullet.update();
        assertEquals(oldY, bullet.y, "Đạn không nên di chuyển khi đã tắt");
    }
}
