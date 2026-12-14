package ir.ut.breakout.controller;

import ir.ut.breakout.config.GameConstants;
import ir.ut.breakout.model.GameModel;
import ir.ut.breakout.model.GameState;
import ir.ut.breakout.model.Paddle;
import ir.ut.breakout.view.BreakoutCanvas;

import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Coordinates input, model updates, and rendering on the Swing event thread. */
public class GameEngine implements ActionListener {
    private final GameModel model;
    private final BreakoutCanvas canvas;
    private final CollisionManager collisionManager;
    private final InputHandler inputHandler;
    private final Timer timer;
    private long lastTime;
    private double accumulator;

    public GameEngine() {
        model = new GameModel();
        canvas = new BreakoutCanvas(model);
        collisionManager = new CollisionManager();
        inputHandler = new InputHandler(model);
        canvas.addKeyListener(inputHandler);
        canvas.addFocusListener(inputHandler);
        timer = new Timer(GameConstants.TIMER_DELAY_MS, this);
        timer.setCoalesce(true);
    }

    public BreakoutCanvas getCanvas() {
        return canvas;
    }

    public void start() {
        lastTime = System.nanoTime();
        accumulator = 0;
        timer.start();
        SwingUtilities.invokeLater(canvas::requestFocusInWindow);
    }

    public void stop() {
        timer.stop();
        model.saveRecord();
    }

    public void tick() {
        GameState state = model.getGameState();
        if (state == GameState.READY || state == GameState.RUNNING) {
            Paddle paddle = model.getPaddle();
            if (inputHandler.isLeftPressed() && !inputHandler.isRightPressed()) {
                paddle.moveLeft();
            } else if (inputHandler.isRightPressed() && !inputHandler.isLeftPressed()) {
                paddle.moveRight();
            }
        }

        if (state == GameState.READY) {
            // Moving the paddle also moves the parked ball.
            model.getBall().attachToPaddle(model.getPaddle());
        } else if (state == GameState.RUNNING) {
            double previousX = model.getBall().getX();
            double previousY = model.getBall().getY();
            model.getBall().move();
            collisionManager.checkWallCollisions(model);
            collisionManager.checkPaddleCollision(model);
            collisionManager.checkBrickCollisions(model, previousX, previousY);

            if (model.getBall().getY() + GameConstants.BALL_DIAMETER
                    > GameConstants.CANVAS_HEIGHT) {
                model.loseLife();
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        long now = System.nanoTime();
        double step = GameConstants.FIXED_STEP_NS;
        accumulator += Math.min(now - lastTime,
                step * GameConstants.MAX_UPDATES_PER_FRAME);
        lastTime = now;
        int updates = 0;
        while (accumulator >= step && updates < GameConstants.MAX_UPDATES_PER_FRAME) {
            tick();
            accumulator -= step;
            updates++;
        }
        if (accumulator >= step) {
            accumulator %= step;
        }
        if (updates > 0) {
            canvas.repaint();
        }
    }
}

