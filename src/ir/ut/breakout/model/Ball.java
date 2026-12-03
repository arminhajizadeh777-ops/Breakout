package ir.ut.breakout.model;

import ir.ut.breakout.config.GameConstants;

import java.util.concurrent.ThreadLocalRandom;

/** A circle represented by its bounding box; position is its upper-left corner. */
public class Ball extends GameObject {
    private double vx;
    private double vy;

    public Ball() {
        super(0, 0, GameConstants.BALL_DIAMETER, GameConstants.BALL_DIAMETER);
    }

    public double getRadius() {
        return GameConstants.BALL_RADIUS;
    }

    public double getVx() {
        return vx;
    }

    public double getVy() {
        return vy;
    }

    public void setVx(double vx) {
        this.vx = vx;
    }

    public void setVy(double vy) {
        this.vy = vy;
    }

    public void move() {
        x += vx;
        y += vy;
    }

    public void reverseX() {
        vx = -vx;
    }

    public void reverseY() {
        vy = -vy;
    }

    /** Park the ball exactly above the paddle and clear its previous velocity. */
    public void attachToPaddle(Paddle paddle) {
        setX(paddle.getX() + (paddle.getWidth() - getWidth()) / 2.0);
        setY(paddle.getY() - getHeight());
        vx = 0.0;
        vy = 0.0;
    }

    /** Launch upwards at fixed speed and a uniformly random angle in [-20°, +20°]. */
    public void launch() {
        double angleDegrees = ThreadLocalRandom.current().nextDouble(
                -GameConstants.LAUNCH_MAX_ANGLE_DEG,
                GameConstants.LAUNCH_MAX_ANGLE_DEG);
        double angle = Math.toRadians(angleDegrees);
        vx = GameConstants.BALL_SPEED * Math.sin(angle);
        vy = -GameConstants.BALL_SPEED * Math.cos(angle);
    }
}
