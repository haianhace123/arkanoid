package com.example.arkanoid1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Kiểm thử logic cơ bản của Boss: nhận sát thương, cooldown, và nổ.
 */
public class BossTest {

    @Test
    void testBossInitialization() {
        Boss boss = new Boss(100, 200, 80, 60, 10, "/com/example/arkanoid1/images/boss.gif");

        assertEquals(100, boss.x);
        assertEquals(200, boss.y);
        assertEquals(80, boss.width);
        assertEquals(60, boss.height);
        assertEquals(10, boss.hp);
        assertFalse(boss.isRemoved, "Boss mới tạo không được đánh dấu xóa");
        assertFalse(boss.isExploding);
    }

    @Test
    void testTakeDamageReducesHp() {
        Boss boss = new Boss(0, 0, 50, 50, 10, "/com/example/arkanoid1/images/boss.gif");

        boss.lastHitTime = System.currentTimeMillis() - 500; // bỏ cooldown
        boss.takeDamage(3);

        assertEquals(7, boss.hp, "HP phải giảm sau khi nhận sát thương");
        assertFalse(boss.isRemoved);
    }

    @Test
    void testTakeDamageTriggersRemovalWhenHpZero() {
        Boss boss = new Boss(0, 0, 50, 50, 2, "/com/example/arkanoid1/images/boss.gif");

        boss.lastHitTime = System.currentTimeMillis() - 500; // bỏ cooldown
        boss.takeDamage(5);

        assertEquals(0, boss.hp, "Khi HP <= 0, boss phải = 0");
        assertTrue(boss.isRemoved, "Boss phải bị xóa khi hết máu");
    }

    @Test
    void testTakeDamageRespectsCooldown() throws InterruptedException {
        Boss boss = new Boss(0, 0, 50, 50, 10, "/com/example/arkanoid1/images/boss.gif");

        boss.lastHitTime = System.currentTimeMillis();
        boss.takeDamage(3);

        // vì trong cooldown → không nhận sát thương
        assertEquals(10, boss.hp, "Trong thời gian cooldown, boss không bị trừ máu");
    }

    @Test
    void testUpdateExplosionRemovesAfter10Frames() {
        Boss boss = new Boss(0, 0, 50, 50, 10, "/com/example/arkanoid1/images/boss.gif");
        boss.isExploding = true;

        for (int i = 0; i < 11; i++) boss.updateExplosion();

        assertTrue(boss.isRemoved, "Sau 10 frame nổ, boss phải bị xóa");
    }

    @Test
    void testUpdateExplosionIncrementsFrame() {
        Boss boss = new Boss(0, 0, 50, 50, 10, "/com/example/arkanoid1/images/boss.gif");
        boss.isExploding = true;

        int oldFrame = boss.explosionFrame;
        boss.updateExplosion();

        assertTrue(boss.explosionFrame > oldFrame, "Frame nổ phải tăng sau mỗi update");
    }
}
