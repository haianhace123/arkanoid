package com.example.arkanoid1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Kiểm thử các hành vi vật lý cơ bản của bóng (Ball).
 */
public class BallTest {

    @Test
    void testUpdatePosition() {
        Ball ball = new Ball(100, 200, 3, -2);
        ball.update();

        assertEquals(103, ball.x, 0.0001, "X phải tăng thêm 3 sau mỗi frame");
        assertEquals(198, ball.y, 0.0001, "Y phải giảm 2 sau mỗi frame (vì bay lên)");
        assertEquals(100, ball.prevX, 0.0001);
        assertEquals(200, ball.prevY, 0.0001);
    }

    @Test
    void testReflectWhenHitTopBoundary() {
        Ball ball = new Ball(50, 5, 0, -3);
        ball.checkCollisionWithBoundaries(0, 500, 0, 700);

        assertTrue(ball.ySpeed > 0, "Bóng phải đổi hướng xuống khi chạm trần");
        assertEquals(5 + ball.radius, ball.y, 0.01, "Bóng nên bị đẩy ra ngoài một chút");
    }

    @Test
    void testReflectWhenHitRightBoundary() {
        Ball ball = new Ball(495, 100, 5, 0);
        ball.checkCollisionWithBoundaries(0, 500, 0, 700);

        assertTrue(ball.xSpeed < 0, "Bóng phải bật ngược sang trái");
        assertEquals(500 - ball.radius, ball.x, 0.01, "Bóng phải được giữ trong biên phải");
    }

    @Test
    void testMarkRemovedWhenFallBelowBottom() {
        Ball ball = new Ball(100, 699, 0, 3);
        ball.update(); // rơi xuống dưới
        ball.checkCollisionWithBoundaries(0, 500, 0, 700);
        assertTrue(ball.isRemoved, "Bóng phải bị đánh dấu là đã rơi khỏi màn hình");
    }

    @Test
    void testHandleSolidCollisionResponseInvertsY() {
        Ball ball = new Ball(50, 50, 2, 4);
        ball.handleSolidCollisionResponse(0, -1); // phản ngược theo Y

        assertEquals(2, ball.xSpeed, 0.001);
        assertEquals(-4, ball.ySpeed, 0.001, "Tốc độ Y phải đảo dấu sau phản xạ");
    }

    @Test
    void testHandleSolidCollisionResponseInvertsX() {
        Ball ball = new Ball(50, 50, -3, 1);
        ball.handleSolidCollisionResponse(1, 0); // phản ngược theo X

        assertEquals(3, ball.xSpeed, 0.001, "Tốc độ X phải đảo dấu sau phản xạ");
        assertEquals(1, ball.ySpeed, 0.001);
    }
}

