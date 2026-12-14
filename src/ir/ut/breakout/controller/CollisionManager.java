package ir.ut.breakout.controller;

import ir.ut.breakout.config.GameConstants;
import ir.ut.breakout.model.Ball;
import ir.ut.breakout.model.Brick;
import ir.ut.breakout.model.GameModel;
import ir.ut.breakout.model.Paddle;

/** Resolves wall, paddle, and maximum-overlap AABB brick collisions. */
public class CollisionManager {
    public void checkWallCollisions(GameModel model) {
        Ball ball = model.getBall();

        if (ball.getX() <= 0) {
            ball.setX(0);
            if (ball.getVx() < 0) ball.reverseX();
        } else if (ball.getX() + GameConstants.BALL_DIAMETER
                >= GameConstants.CANVAS_WIDTH) {
            ball.setX(GameConstants.CANVAS_WIDTH - GameConstants.BALL_DIAMETER);
            if (ball.getVx() > 0) ball.reverseX();
        }

        // The HUD is a solid top boundary: the ball never enters y < 35.
        if (ball.getY() <= GameConstants.HUD_HEIGHT) {
            ball.setY(GameConstants.HUD_HEIGHT);
            if (ball.getVy() < 0) ball.reverseY();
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

    /** Choose exactly one intersected brick: the one with greatest overlap area. */
    public void checkBrickCollisions(GameModel model) {
        Ball ball = model.getBall();
        checkBrickCollisions(model, ball.getX() - ball.getVx(),
                ball.getY() - ball.getVy());
    }

    public void checkBrickCollisions(GameModel model, double previousX, double previousY) {
        Ball ball = model.getBall();
        Brick[][] bricks = model.getBricks();
        Brick selected = null;
        double largestArea = 0.0;
        double selectedOverlapX = 0.0;
        double selectedOverlapY = 0.0;

        for (int row = 0; row < GameConstants.BRICK_ROWS; row++) {
            for (int col = 0; col < GameConstants.BRICK_COLS; col++) {
                Brick brick = bricks[row][col];
                if (brick.isDestroyed() || !ball.intersects(brick)) {
                    continue;
                }

                double overlapX = Math.min(ball.getX() + ball.getWidth(),
                        brick.getX() + brick.getWidth())
                        - Math.max(ball.getX(), brick.getX());
                double overlapY = Math.min(ball.getY() + ball.getHeight(),
                        brick.getY() + brick.getHeight())
                        - Math.max(ball.getY(), brick.getY());
                double area = overlapX * overlapY;

                if (area > largestArea) {
                    largestArea = area;
                    selectedOverlapX = overlapX;
                    selectedOverlapY = overlapY;
                    selected = brick;
                }
            }
        }

        if (selected == null) {
            return;
        }

        // Preserve the required minimum-overlap reflection axis.
        // Use the previous position to choose the contact side when possible.
        if (selectedOverlapX < selectedOverlapY) {
            boolean fromLeft = previousX + ball.getWidth() <= selected.getX();
            boolean fromRight = previousX >= selected.getX() + selected.getWidth();
            if (!fromLeft && !fromRight) {
                fromLeft = ball.getX() + ball.getWidth() / 2.0
                        <= selected.getX() + selected.getWidth() / 2.0;
            }
            ball.setX(fromLeft ? selected.getX() - ball.getWidth()
                    : selected.getX() + selected.getWidth());
            ball.setVx(fromLeft ? -Math.abs(ball.getVx()) : Math.abs(ball.getVx()));
        } else {
            boolean fromAbove = previousY + ball.getHeight() <= selected.getY();
            boolean fromBelow = previousY >= selected.getY() + selected.getHeight();
            if (!fromAbove && !fromBelow) {
                fromAbove = ball.getY() + ball.getHeight() / 2.0
                        <= selected.getY() + selected.getHeight() / 2.0;
            }
            ball.setY(fromAbove ? selected.getY() - ball.getHeight()
                    : selected.getY() + selected.getHeight());
            ball.setVy(fromAbove ? -Math.abs(ball.getVy()) : Math.abs(ball.getVy()));
        }

        if (selected.hit()) {
            model.addScore(GameConstants.BRICK_SCORE);
            model.decrementRemainingBricks();
        }
    }
}
