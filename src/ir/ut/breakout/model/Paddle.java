package ir.ut.breakout.model;

import ir.ut.breakout.config.GameConstants;

/** Player paddle. Its horizontal position always stays inside the canvas. */
public class Paddle extends GameObject {
    public Paddle() {
        super(GameConstants.PADDLE_INITIAL_X, GameConstants.PADDLE_Y,
                GameConstants.PADDLE_WIDTH, GameConstants.PADDLE_HEIGHT);
    }

    public void moveLeft() {
        setX(x - GameConstants.PADDLE_SPEED);
    }

    public void moveRight() {
        setX(x + GameConstants.PADDLE_SPEED);
    }

    public void reset() {
        setX(GameConstants.PADDLE_INITIAL_X);
    }

    @Override
    public void setX(double x) {
        super.setX(Math.max(GameConstants.PADDLE_MIN_X,
                Math.min(GameConstants.PADDLE_MAX_X, x)));
    }
}

