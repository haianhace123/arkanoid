package com.example.arkanoid1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Kiểm thử logic rơi, va chạm và hiệu ứng của vật phẩm (Item).
 */
public class ItemTest {

    @Test
    void testItemFallsDownWhenActive() {
        Item item = new Item(100, 50, "health");
        double oldY = item.getY();

        item.update();

        assertTrue(item.getY() > oldY, "Vật phẩm phải rơi xuống (tọa độ Y tăng)");
    }

    @Test
    void testItemDoesNotMoveWhenInactive() {
        Item item = new Item(100, 50, "health");
        item.deactivate();
        double oldY = item.getY();

        item.update();

        assertEquals(oldY, item.getY(), "Vật phẩm không được rơi khi đã bị tắt");
    }

    @Test
    void testDeactivateWorks() {
        Item item = new Item(120, 80, "powerItem");
        item.deactivate();

        assertFalse(item.isActive(), "Sau deactivate(), vật phẩm phải không hoạt động");
    }

    @Test
    void testBombItemFallsFaster() {
        Item normalItem = new Item(200, 50, "health");
        Item bombItem = new Item(200, 50, "bombItem");

        // Cập nhật 1 frame để so sánh
        normalItem.update();
        bombItem.update();

        assertTrue(bombItem.getY() - 50 > normalItem.getY() - 50, "Bomb phải rơi nhanh hơn vật phẩm thường");
    }

    @Test
    void testEffectForPowerItemIsValid() {
        Item item = new Item(0, 0, "powerItem");
        String effect = item.getEffect();

        assertTrue(
                effect.equals("x2Paddle") ||
                        effect.equals("x2SpeedPoint") ||
                        effect.equals("shooting") ||
                        effect.equals("balls"),
                "Hiệu ứng của powerItem phải nằm trong tập hợp hợp lệ"
        );
    }

    @Test
    void testEffectForSecretBoxIsValid() {
        Item item = new Item(0, 0, "secretBox");
        String effect = item.getEffect();

        assertTrue(
                effect.equals("halfPaddle") ||
                        effect.equals("minusHealth") ||
                        effect.equals("shooting") ||
                        effect.equals("balls") ||
                        effect.equals("x2Paddle"),
                "Hiệu ứng của secretBox phải nằm trong danh sách hợp lệ"
        );
    }

    @Test
    void testEffectForBombItemAlwaysBomb() {
        Item item = new Item(50, 50, "bombItem");
        assertEquals("bomb", item.getEffect(), "BombItem luôn phải có hiệu ứng 'bomb'");
    }

    @Test
    void testEffectForHealthItemDefaultHealth() {
        Item item = new Item(10, 10, "health");
        assertEquals("health", item.getEffect(), "Item health luôn mang hiệu ứng 'health'");
    }

    @Test
    void testIntersectsReturnsTrueWhenOverlap() {
        Item item = new Item(100, 100, "health");
        boolean hit = item.intersects(90, 90, 30, 30);
        assertTrue(hit, "Vật phẩm trong vùng người chơi → phải va chạm");
    }

    @Test
    void testIntersectsReturnsFalseWhenFarAway() {
        Item item = new Item(100, 100, "health");
        boolean hit = item.intersects(300, 300, 20, 20);
        assertFalse(hit, "Vật phẩm ở xa → không va chạm");
    }
}
