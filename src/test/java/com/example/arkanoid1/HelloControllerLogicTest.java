package com.example.arkanoid1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Kiểm thử các hàm logic thuần túy trong HelloController
 * (không phụ thuộc vào JavaFX UI).
 */
/*public class HelloControllerLogicTest {

    private HelloController controller;

    @BeforeEach
    void setup() {
        controller = new HelloController();
    }

    @Test
    void testScaledPaddleWidthAndHeight() {
        // actualPaddleWidth = 70, paddleScale = 1.45
        double width = invoke(controller, "getScaledPaddleWidth");
        double height = invoke(controller, "getScaledPaddleHeight");

        assertEquals(70 * 1.45, width, 0.001, "Chiều rộng paddle phải nhân tỉ lệ scale");
        assertEquals(14, height, 0.001, "Chiều cao paddle cố định 14");
    }

    @Test
    void testResetAllBuffsResetsEverything() throws Exception {
        controller.shootingActive = true;
        controller.isPaddleExpanded = true;
        controller.isPaddleShrunk = true;
        controller.isSpeedBuffActive = true;
        controller.BALL_SPEED = 5;
        controller.originalBallSpeed = 10;

        var method = HelloController.class.getDeclaredMethod("resetAllBuffs");
        method.setAccessible(true);
        method.invoke(controller);

        assertFalse(controller.shootingActive, "Bắn phải tắt");
        assertFalse(controller.isPaddleExpanded, "Paddle to phải tắt");
        assertFalse(controller.isPaddleShrunk, "Paddle nhỏ phải tắt");
        assertFalse(controller.isSpeedBuffActive, "Buff tốc độ phải tắt");
        assertEquals(1.45, controller.paddleScale, 0.001, "Paddle scale phải về 1.45");
        assertEquals(11.0, controller.BALL_SPEED, 0.001, "BALL_SPEED phải về 11.0");
    }

    @Test
    void testTestWallCollisionReturnsMinusWhenNoCollision() throws Exception {
        Ball ball = new Ball(100, 100, 0, 0);
        Wall wall = new Wall(200, 200, "red", 1);

        var method = HelloController.class.getDeclaredMethod("testWallCollision", Ball.class, Wall.class);
        method.setAccessible(true);
        double t = (double) method.invoke(controller, ball, wall);

        assertEquals(-1, t, "Nếu không va chạm, testWallCollision trả về -1");
    }

    @Test
    void testTestWallCollisionReturnsValidValueWhenClose() throws Exception {
        Ball ball = new Ball(50, 50, 5, 5);
        ball.prevX = 48;
        ball.prevY = 48;
        Wall wall = new Wall(55, 55, "blue", 1);

        var method = HelloController.class.getDeclaredMethod("testWallCollision", Ball.class, Wall.class);
        method.setAccessible(true);
        double t = (double) method.invoke(controller, ball, wall);

        assertTrue(t >= 0 && t <= 1, "Nếu bóng đi xuyên qua tường, phải có tEntry hợp lệ");
    }

    @Test
    void testTestBossCollisionReturnsMinusWhenNoCollision() throws Exception {
        Ball ball = new Ball(0, 0, 0, 0);
        Boss boss = new Boss(100, 100, 80, 50, 10, "/com/example/arkanoid1/images/boss.gif");

        var method = HelloController.class.getDeclaredMethod("testBossCollision", Ball.class, Boss.class);
        method.setAccessible(true);
        double t = (double) method.invoke(controller, ball, boss);

        assertEquals(-1, t, "Không va chạm → phải trả về -1");
    }

    // Utility để gọi private method
    private static double invoke(HelloController controller, String methodName) {
        try {
            var m = HelloController.class.getDeclaredMethod(methodName);
            m.setAccessible(true);
            return (double) m.invoke(controller);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

*/
