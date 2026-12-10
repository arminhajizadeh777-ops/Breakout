package ir.ut.breakout.model;

import ir.ut.breakout.config.GameConstants;

/** A two-hit brick: the first impact cracks it and the second destroys it. */
public class StrongBrick extends Brick {
    public StrongBrick(double x, double y, int row, int col) {
        super(x, y, row, col, GameConstants.BRICK_STRONG_HIT_POINTS);
    }

    @Override
    public boolean isDamaged() {
        return hitPoints == GameConstants.BRICK_NORMAL_HIT_POINTS;
    }
}
