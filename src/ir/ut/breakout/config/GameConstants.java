package ir.ut.breakout.config;

import java.awt.Color;

/** All geometry, timing, and presentation constants live here. */
public final class GameConstants {
    private GameConstants() {
    }

    public static final int CANVAS_WIDTH = 800;
    public static final int CANVAS_HEIGHT = 600;
    public static final int HUD_HEIGHT = 35;

    public static final int FPS = 60;
    public static final int TIMER_DELAY_MS = 4;
    public static final double FIXED_STEP_NS = 1_000_000_000.0 / FPS;
    public static final int MAX_UPDATES_PER_FRAME = 5;

    public static final int INITIAL_LIVES = 3;
    public static final int BRICK_SCORE = 100;

    public static final int PADDLE_WIDTH = 100;
    public static final int PADDLE_HEIGHT = 15;
    public static final int PADDLE_Y = 545;
    public static final int PADDLE_INITIAL_X = 350;
    public static final int PADDLE_MIN_X = 0;
    public static final int PADDLE_MAX_X = 700;
    public static final double PADDLE_SPEED = 8.0;

    public static final int BALL_RADIUS = 8;
    public static final int BALL_DIAMETER = 16;
    public static final double BALL_SPEED = 6.0;
    public static final double MAX_BOUNCE_ANGLE_DEG = 60.0;
    public static final double LAUNCH_MAX_ANGLE_DEG = 20.0;

    public static final int BRICK_ROWS = 5;
    public static final int BRICK_COLS = 8;
    public static final int BRICK_WIDTH = 85;
    public static final int BRICK_HEIGHT = 25;
    public static final int BRICK_GAP = 6;
    public static final int BRICK_START_X = 39;
    public static final int BRICK_START_Y = 60;
    public static final int BRICK_STEP_X = 91;
    public static final int BRICK_STEP_Y = 31;
    public static final int BRICK_NORMAL_HIT_POINTS = 1;
    public static final int BRICK_STRONG_HIT_POINTS = 2;
    public static final int BRICK_STRONG_ROWS = 2;

    public static final Color COLOR_BG = new Color(0x0B1221);
    public static final Color COLOR_HUD_BG = new Color(0x17243A);
    public static final Color COLOR_HUD_TEXT = new Color(0xF5F7FF);
    public static final Color COLOR_PADDLE = new Color(0x65D9F4);
    public static final Color COLOR_BALL = new Color(0xFFFFFF);
    public static final Color COLOR_ROW_0_GOLD = new Color(0xFFC857);
    public static final Color COLOR_ROW_1_SILVER = new Color(0xC5D1E6);
    public static final Color COLOR_ROW_2_EMERALD = new Color(0x45D7A6);
    public static final Color COLOR_ROW_3_CYAN = new Color(0x5DCEF5);
    public static final Color COLOR_ROW_4_CORAL = new Color(0xF58F7B);
    public static final Color COLOR_OVERLAY_SHADE = new Color(0, 0, 0, 150);

    // View-only constants for the first milestone.
    public static final int HUD_SIDE_PADDING = 16;
    public static final int HUD_TEXT_BASELINE = 24;
    public static final int HUD_FONT_SIZE = 14;
    public static final int PADDLE_CORNER_ARC = 12;
    public static final int BRICK_CORNER_ARC = 6;
    public static final int BRICK_CRACK_INSET = 5;
    public static final float BRICK_CRACK_WIDTH = 2.0f;
    public static final int READY_TITLE_FONT_SIZE = 32;
    public static final int READY_HINT_FONT_SIZE = 16;
    public static final int READY_TITLE_Y = 285;
    public static final int READY_HINT_Y = 321;
}

