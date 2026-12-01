package ir.ut.breakout.controller;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/** Tracks held keys; the game loop, not key-repeat events, drives movement. */
public class InputHandler extends KeyAdapter implements FocusListener {
    private boolean leftPressed;
    private boolean rightPressed;
    private boolean leftArrowPressed;
    private boolean aPressed;
    private boolean rightArrowPressed;
    private boolean dPressed;

    @Override
    public void keyPressed(KeyEvent event) {
        updateKey(event.getKeyCode(), true);
    }

    @Override
    public void keyReleased(KeyEvent event) {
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
        leftArrowPressed = false;
        aPressed = false;
        rightArrowPressed = false;
        dPressed = false;
        leftPressed = false;
        rightPressed = false;
    }
}

