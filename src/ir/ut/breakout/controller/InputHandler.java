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
    private boolean leftArrowPressed;
    private boolean aPressed;
    private boolean rightArrowPressed;
    private boolean dPressed;

    public InputHandler(GameModel model) {
        this.model = model;
    }

    @Override
    public void keyPressed(KeyEvent event) {
        if (event.getKeyCode() == KeyEvent.VK_SPACE) {
            if (!spacePressed) {
                spacePressed = true;
                if (model.getGameState() == GameState.READY) {
                    model.getBall().launch();
                    model.setGameState(GameState.RUNNING);
                }
            }
            return;
        }
        updateKey(event.getKeyCode(), true);
    }

    @Override
    public void keyReleased(KeyEvent event) {
        if (event.getKeyCode() == KeyEvent.VK_SPACE) {
            spacePressed = false;
            return;
        }
        updateKey(event.getKeyCode(), false);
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
        leftArrowPressed = false;
        aPressed = false;
        rightArrowPressed = false;
        dPressed = false;
        leftPressed = false;
        rightPressed = false;
    }
}

