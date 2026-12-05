package ir.ut.breakout.controller;

import ir.ut.breakout.config.GameConstants;
import ir.ut.breakout.model.Ball;
import ir.ut.breakout.model.GameModel;
import ir.ut.breakout.model.Paddle;

/** Resolves wall and paddle collisions; brick collisions arrive in milestone 4. */
public class CollisionManager {
    public void checkWallCollisions(GameModel model) {
        Ball ball = model.getBall();

        if (ball.getX() <= 0) {
            ball.setX(0);
            ball.reverseX();
        } else if (ball.getX() + GameConstants.BALL_DIAMETER
                >= GameConstants.CANVAS_WIDTH) {
            ball.setX(GameConstants.CANVAS_WIDTH - GameConstants.BALL_DIAMETER);
            ball.reverseX();
        }

        // The HUD is a solid top boundary: the ball never enters y < 35.
        if (ball.getY() <= GameConstants.HUD_HEIGHT) {
            ball.setY(GameConstants.HUD_HEIGHT);
            ball.reverseY();
        }
    }

    /** Deflect the ball according to its horizontal impact position on the paddle. */
    public void checkPaddleCollision(GameModel model) {
        Ball ball = model.getBall();
        Paddle paddle = model.getPaddle();

        // A ball that is moving upward must not bounce on the paddle again.
        if (ball.getVy() <= 0 || !ball.intersects(paddle)) {
            return;
        }

        double paddleCenter = paddle.getX() + paddle.getWidth() / 2.0;
        double halfWidth = paddle.getWidth() / 2.0;
        double ballCenter = ball.getX() + ball.getRadius();
        double deltaX = ballCenter - paddleCenter;
        double offset = Math.max(-1.0, Math.min(1.0, deltaX / halfWidth));
        double angle = offset * Math.toRadians(GameConstants.MAX_BOUNCE_ANGLE_DEG);

        double speed = Math.hypot(ball.getVx(), ball.getVy());
        ball.setVx(speed * Math.sin(angle));
        ball.setVy(-Math.abs(speed * Math.cos(angle)));

        // Separate overlapping bounding boxes to prevent sticking/jitter.
        ball.setY(paddle.getY() - 2 * ball.getRadius());
    }
}
