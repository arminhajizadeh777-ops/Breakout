package ir.ut.breakout.controller;

import ir.ut.breakout.model.GameModel;
import ir.ut.breakout.model.GameState;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/** Tracks held keys; the game loop, not key-repeat events, drives movement. */
public class InputHandler extends KeyAdapter implements FocusListener {
    private final GameModel model;
    private boolean leftPressed;
    private boolean rightPressed;
    private boolean spacePressed;
    private boolean pausePressed;
    private boolean resetPressed;
    private boolean storagePressed;
    private boolean leftArrowPressed;
    private boolean aPressed;
    private boolean rightArrowPressed;
    private boolean dPressed;

    public InputHandler(GameModel model) {
        this.model = model;
    }

    @Override
    public void keyPressed(KeyEvent event) {
        int code = event.getKeyCode();
        if (code == KeyEvent.VK_SPACE) {
            if (!spacePressed) {
                spacePressed = true;
                if (model.getGameState() == GameState.READY) {
                    model.getBall().launch();
                    model.setGameState(GameState.RUNNING);
                }
            }
            return;
        }

        if (code == KeyEvent.VK_P) {
            if (!pausePressed) {
                pausePressed = true;
                GameState state = model.getGameState();
                if (state == GameState.RUNNING) {
                    model.setGameState(GameState.PAUSED);
                } else if (state == GameState.PAUSED) {
                    model.setGameState(GameState.RUNNING);
                }
            }
            return;
        }

        if (code == KeyEvent.VK_R) {
            if (!resetPressed) {
                resetPressed = true;
                model.resetGame();
            }
            return;
        }

        if (code == KeyEvent.VK_M) {
            if (!storagePressed) {
                storagePressed = true;
                model.toggleStorageStrategy();
            }
            return;
        }

        updateKey(code, true);
    }

    @Override
    public void keyReleased(KeyEvent event) {
        int code = event.getKeyCode();
        switch (code) {
            case KeyEvent.VK_SPACE:
                spacePressed = false;
                break;
            case KeyEvent.VK_P:
                pausePressed = false;
                break;
            case KeyEvent.VK_R:
                resetPressed = false;
                break;
            case KeyEvent.VK_M:
                storagePressed = false;
                break;
            default:
                updateKey(code, false);
                break;
        }
    }

    private void updateKey(int code, boolean pressed) {
        switch (code) {
            case KeyEvent.VK_LEFT:
                leftArrowPressed = pressed;
                break;
            case KeyEvent.VK_A:
                aPressed = pressed;
                break;
            case KeyEvent.VK_RIGHT:
                rightArrowPressed = pressed;
                break;
            case KeyEvent.VK_D:
                dPressed = pressed;
                break;
            default:
                return;
        }
        leftPressed = leftArrowPressed || aPressed;
        rightPressed = rightArrowPressed || dPressed;
    }

    public boolean isLeftPressed() {
        return leftPressed;
    }

    public boolean isRightPressed() {
        return rightPressed;
    }

    @Override
    public void focusGained(FocusEvent event) {
        // No change needed.
    }

    @Override
    public void focusLost(FocusEvent event) {
        spacePressed = false;
        pausePressed = false;
        resetPressed = false;
        storagePressed = false;
        leftArrowPressed = false;
        aPressed = false;
        rightArrowPressed = false;
        dPressed = false;
        leftPressed = false;
        rightPressed = false;
    }
}

