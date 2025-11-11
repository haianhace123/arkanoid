package com.example.arkanoid1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Kiểm thử các hành vi chính của tường (Wall):
 * - Mất máu và nổ
 * - Xóa sau khi nổ xong
 * - Khởi tạo và trả về khung hình hợp lệ
 */
public class WallTest {

    @Test
    void testInitialValues() {
        Wall wall = new Wall(100, 200, "red", 1);

        assertEquals(100, wall.x);
        assertEquals(200, wall.y);
        assertEquals("red", wall.wallType);
        assertFalse(wall.isRemoved);
        assertFalse(wall.isExploding);
        assertEquals(4, wall.health, "Máu mặc định phải là 4");
        assertEquals(4, wall.maxHealth);
    }

    @Test
    void testTakeDamageDecreasesHealth() {
        Wall wall = new Wall(50, 50, "blue", 1);
        int oldHealth = wall.health;

        wall.takeDamage();

        assertEquals(oldHealth - 1, wall.health, "Gạch phải mất 1 máu sau khi bị bắn");
        assertFalse(wall.isExploding, "Gạch chưa nổ khi vẫn còn máu");
        assertFalse(wall.isRemoved, "Gạch chưa bị xóa khi còn máu");
    }

    @Test
    void testTakeDamageTriggersExplosionWhenHealthZero() {
        Wall wall = new Wall(0, 0, "green", 1);
        wall.health = 1; // còn 1 máu
        wall.takeDamage();

        assertTrue(wall.isExploding, "Khi máu = 0, gạch phải nổ");
        assertEquals(0, wall.health);
        assertFalse(wall.isRemoved, "Gạch chỉ bị xóa sau khi updateExplosion đủ frame");
    }

    @Test
    void testUpdateExplosionRemovesWallAfter10Frames() {
        Wall wall = new Wall(0, 0, "orange", 1);
        wall.startExplosion();

        for (int i = 0; i <= 10; i++) {
            wall.updateExplosion();
        }

        assertTrue(wall.isRemoved, "Sau 10 frame nổ, gạch phải bị xóa");
    }

    @Test
    void testStartExplosionSetsFlag() {
        Wall wall = new Wall(10, 10, "pink", 1);
        wall.startExplosion();
        assertTrue(wall.isExploding, "startExplosion() phải đặt isExploding = true");
        assertEquals(0, wall.explosionFrame);
    }

    @Test
    void testUpdateExplosionIncrementsFrame() {
        Wall wall = new Wall(10, 10, "gray", 1);
        wall.startExplosion();
        int oldFrame = wall.explosionFrame;
        wall.updateExplosion();
        assertTrue(wall.explosionFrame > oldFrame, "Frame nổ phải tăng dần sau mỗi update");
    }

    @Test
    void testGetCurrentFrameReturnsNullIfRemoved() {
        Wall wall = new Wall(20, 20, "red", 1);
        wall.isRemoved = true;
        assertNull(wall.getCurrentFrame(), "Gạch đã xóa thì không trả về frame hình ảnh");
    }

    @Test
    void testGetCurrentFrameReturnsFrameIfAlive() {
        Wall wall = new Wall(30, 30, "blue", 1);
        assertNotNull(wall.getCurrentFrame(), "Phải trả về frame hợp lệ khi gạch còn tồn tại");
    }
}
