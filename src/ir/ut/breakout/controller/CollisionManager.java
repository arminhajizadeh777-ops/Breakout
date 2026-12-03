package ir.ut.breakout.controller;

import ir.ut.breakout.config.GameConstants;
import ir.ut.breakout.model.Ball;
import ir.ut.breakout.model.GameModel;

/** Wall collisions for milestone 2; paddle and brick collisions arrive later. */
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
}
