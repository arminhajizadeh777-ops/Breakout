package ir.ut.breakout.view;

import ir.ut.breakout.config.GameConstants;
import ir.ut.breakout.model.Ball;
import ir.ut.breakout.model.Brick;
import ir.ut.breakout.model.GameState;
import ir.ut.breakout.model.Paddle;
import ir.ut.breakout.model.ReadOnlyGameModel;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Stroke;

/** Presentation only: reads the model, paints the scene, never mutates gameplay. */
public class BreakoutCanvas extends JPanel {
    private static final Font HUD_FONT = new Font(Font.SANS_SERIF, Font.BOLD, GameConstants.HUD_FONT_SIZE);
    private static final Font TITLE_FONT = new Font(Font.SANS_SERIF, Font.BOLD, GameConstants.READY_TITLE_FONT_SIZE);
    private static final Font HINT_FONT = new Font(Font.SANS_SERIF, Font.PLAIN, GameConstants.READY_HINT_FONT_SIZE);
    private static final Stroke CRACK_STROKE = new BasicStroke(GameConstants.BRICK_CRACK_WIDTH);
    private static final Color[] DAMAGED_COLORS = {
        GameConstants.COLOR_ROW_0_GOLD.darker(), GameConstants.COLOR_ROW_1_SILVER.darker(),
        GameConstants.COLOR_ROW_2_EMERALD.darker(), GameConstants.COLOR_ROW_3_CYAN.darker(),
        GameConstants.COLOR_ROW_4_CORAL.darker()
    };
    private final ReadOnlyGameModel model;

    public BreakoutCanvas(ReadOnlyGameModel model) {
        this.model = model;
        setPreferredSize(new Dimension(GameConstants.CANVAS_WIDTH,
                GameConstants.CANVAS_HEIGHT));
        setBackground(GameConstants.COLOR_BG);
        setDoubleBuffered(true);
        setFocusable(true);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            drawHud(g);
            drawBricks(g);
            drawPaddle(g);
            drawBall(g);
            drawStateMessage(g);
        } finally {
            g.dispose();
        }
    }

    private void drawHud(Graphics2D g) {
        g.setColor(GameConstants.COLOR_HUD_BG);
        g.fillRect(0, 0, GameConstants.CANVAS_WIDTH, GameConstants.HUD_HEIGHT);

        g.setColor(GameConstants.COLOR_HUD_TEXT);
        g.setFont(HUD_FONT);
        FontMetrics metrics = g.getFontMetrics();

        g.drawString("BREAKOUT  |  BRICKS: " + model.getRemainingBricks(),
                GameConstants.HUD_SIDE_PADDING,
                GameConstants.HUD_TEXT_BASELINE);

        String livesText = "LIVES: " + model.getLives();
        g.drawString(livesText,
                (GameConstants.CANVAS_WIDTH - metrics.stringWidth(livesText)) / 2,
                GameConstants.HUD_TEXT_BASELINE);

        String scoreText = "SCORE: " + model.getScore()
                + "    BEST: " + model.getHighScore()
                + "    [" + model.getStorageModeName() + "]";
        g.drawString(scoreText,
                GameConstants.CANVAS_WIDTH - GameConstants.HUD_SIDE_PADDING
                        - metrics.stringWidth(scoreText),
                GameConstants.HUD_TEXT_BASELINE);
    }

    private void drawBricks(Graphics2D g) {
        for (Brick[] row : model.getBricks()) {
            for (Brick brick : row) {
                if (brick.isDestroyed()) {
                    continue;
                }

                int x = (int) Math.round(brick.getX());
                int y = (int) Math.round(brick.getY());
                int width = (int) brick.getWidth();
                int height = (int) brick.getHeight();
                Color color = colorForRow(brick.getRow());

                g.setColor(brick.isDamaged() ? DAMAGED_COLORS[brick.getRow()] : color);
                g.fillRoundRect(x, y, width, height,
                        GameConstants.BRICK_CORNER_ARC,
                        GameConstants.BRICK_CORNER_ARC);

                if (brick.isDamaged()) {
                    Stroke oldStroke = g.getStroke();
                    g.setStroke(CRACK_STROKE);
                    g.setColor(GameConstants.COLOR_BG);
                    g.drawLine(x + GameConstants.BRICK_CRACK_INSET,
                            y + GameConstants.BRICK_CRACK_INSET,
                            x + width - GameConstants.BRICK_CRACK_INSET,
                            y + height - GameConstants.BRICK_CRACK_INSET);
                    g.setStroke(oldStroke);
                }
            }
        }
    }

    private Color colorForRow(int row) {
        switch (row) {
            case 0:
                return GameConstants.COLOR_ROW_0_GOLD;
            case 1:
                return GameConstants.COLOR_ROW_1_SILVER;
            case 2:
                return GameConstants.COLOR_ROW_2_EMERALD;
            case 3:
                return GameConstants.COLOR_ROW_3_CYAN;
            case 4:
                return GameConstants.COLOR_ROW_4_CORAL;
            default:
                throw new IllegalArgumentException("Unexpected brick row: " + row);
        }
    }

    private void drawPaddle(Graphics2D g) {
        Paddle paddle = model.getPaddle();
        g.setColor(GameConstants.COLOR_PADDLE);
        g.fillRoundRect((int) Math.round(paddle.getX()),
                (int) Math.round(paddle.getY()),
                (int) paddle.getWidth(),
                (int) paddle.getHeight(),
                GameConstants.PADDLE_CORNER_ARC,
                GameConstants.PADDLE_CORNER_ARC);
    }

    private void drawBall(Graphics2D g) {
        Ball ball = model.getBall();
        g.setColor(GameConstants.COLOR_BALL);
        g.fillOval((int) Math.round(ball.getX()),
                (int) Math.round(ball.getY()),
                (int) ball.getWidth(),
                (int) ball.getHeight());
    }

    private void drawStateMessage(Graphics2D g) {
        GameState state = model.getGameState();
        if (state == GameState.RUNNING) {
            return;
        }

        String title;
        String hint;
        switch (state) {
            case READY:
                title = "PRESS SPACE TO SERVE";
                hint = "LEFT / RIGHT or A / D  |  R: Reset  |  M: Storage";
                break;
            case PAUSED:
                title = "PAUSED";
                hint = "P: Resume  |  R: Reset  |  M: Storage";
                break;
            case GAME_OVER:
                title = "GAME OVER";
                hint = "Press R to play again";
                break;
            case VICTORY:
                title = "VICTORY!";
                hint = "All bricks cleared - press R to play again";
                break;
            default:
                return;
        }

        if (state != GameState.READY) {
            g.setColor(GameConstants.COLOR_OVERLAY_SHADE);
            g.fillRect(0, GameConstants.HUD_HEIGHT, GameConstants.CANVAS_WIDTH,
                    GameConstants.CANVAS_HEIGHT - GameConstants.HUD_HEIGHT);
        }

        g.setColor(GameConstants.COLOR_HUD_TEXT);
        g.setFont(TITLE_FONT);
        drawCentered(g, title, GameConstants.READY_TITLE_Y);

        g.setFont(HINT_FONT);
        drawCentered(g, hint, GameConstants.READY_HINT_Y);
    }

    private void drawCentered(Graphics2D g, String text, int baseline) {
        int textWidth = g.getFontMetrics().stringWidth(text);
        g.drawString(text, (GameConstants.CANVAS_WIDTH - textWidth) / 2, baseline);
    }
}

