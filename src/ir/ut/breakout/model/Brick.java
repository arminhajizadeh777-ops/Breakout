package ir.ut.breakout.model;

import ir.ut.breakout.config.GameConstants;

/** A brick stays in the grid after destruction, with zero remaining HP. */
public class Brick extends GameObject {
    protected int hitPoints;
    protected final int maxHitPoints;
    private final int row;
    private final int col;

    public Brick(double x, double y, int row, int col) {
        this(x, y, row, col, GameConstants.BRICK_NORMAL_HIT_POINTS);
    }

    protected Brick(double x, double y, int row, int col, int initialHitPoints) {
        super(x, y, GameConstants.BRICK_WIDTH, GameConstants.BRICK_HEIGHT);
        if (initialHitPoints <= 0) {
            throw new IllegalArgumentException("Brick hit points must be positive");
        }
        this.row = row;
        this.col = col;
        this.maxHitPoints = initialHitPoints;
        this.hitPoints = initialHitPoints;
    }

    /** Return true only on the hit that destroys this brick. */
    public boolean hit() {
        if (isDestroyed()) {
            return false;
        }
        hitPoints--;
        return isDestroyed();
    }

    public boolean isDestroyed() {
        return hitPoints == 0;
    }

    public boolean isDamaged() {
        return false;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public int getHitPoints() {
        return hitPoints;
    }
}
