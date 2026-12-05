package ir.ut.breakout.view;

import ir.ut.breakout.config.GameConstants;
import ir.ut.breakout.model.Ball;
import ir.ut.breakout.model.GameState;
import ir.ut.breakout.model.Paddle;
import ir.ut.breakout.model.ReadOnlyGameModel;

import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/** Presentation only: reads the model, paints the scene, never mutates gameplay. */
public class BreakoutCanvas extends JPanel {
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
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, GameConstants.HUD_FONT_SIZE));
        FontMetrics metrics = g.getFontMetrics();

        g.drawString("BREAKOUT", GameConstants.HUD_SIDE_PADDING,
                GameConstants.HUD_TEXT_BASELINE);

        String livesText = "LIVES: " + model.getLives();
        g.drawString(livesText,
                (GameConstants.CANVAS_WIDTH - metrics.stringWidth(livesText)) / 2,
                GameConstants.HUD_TEXT_BASELINE);

        String scoreText = "SCORE: " + model.getScore()
                + "    BEST: " + model.getHighScore();
        g.drawString(scoreText,
                GameConstants.CANVAS_WIDTH - GameConstants.HUD_SIDE_PADDING
                        - metrics.stringWidth(scoreText),
                GameConstants.HUD_TEXT_BASELINE);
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
        if (state != GameState.READY && state != GameState.GAME_OVER) {
            return;
        }

        g.setColor(GameConstants.COLOR_HUD_TEXT);
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD,
                GameConstants.READY_TITLE_FONT_SIZE));
        drawCentered(g, state == GameState.READY
                        ? "PRESS SPACE TO SERVE" : "GAME OVER",
                GameConstants.READY_TITLE_Y);

        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN,
                GameConstants.READY_HINT_FONT_SIZE));
        drawCentered(g, state == GameState.READY
                        ? "Move with LEFT / RIGHT or A / D"
                        : "All three lives lost - restart to try again",
                GameConstants.READY_HINT_Y);
    }

    private void drawCentered(Graphics2D g, String text, int baseline) {
        int textWidth = g.getFontMetrics().stringWidth(text);
        g.drawString(text, (GameConstants.CANVAS_WIDTH - textWidth) / 2, baseline);
    }
}

