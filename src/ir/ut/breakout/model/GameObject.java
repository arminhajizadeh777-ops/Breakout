package ir.ut.breakout.model;

/** Pure geometry: no Swing/AWT dependencies. Coordinates use the upper-left corner. */
public abstract class GameObject {
    protected double x;
    protected double y;
    protected final double width;
    protected final double height;

    protected GameObject(double x, double y, double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Object dimensions must be positive");
        }
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    /** AABB intersection with positive overlapping area (touching edges is not a hit). */
    public boolean intersects(GameObject other) {
        return x < other.x + other.width
                && x + width > other.x
                && y < other.y + other.height
                && y + height > other.y;
    }
}

