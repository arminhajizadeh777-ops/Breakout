package ir.ut.breakout.model;

import ir.ut.breakout.config.GameConstants;

/** Owns gameplay state; the view cannot change it through ReadOnlyGameModel. */
public class GameModel implements ReadOnlyGameModel {
    private final Paddle paddle;
    private int score;
    private int highScore;
    private int lives;
    private GameState gameState;

    public GameModel() {
        paddle = new Paddle();
        resetGame();
    }

    /** Keep the high score while returning the playfield to the start. */
    public void resetGame() {
        score = 0;
        lives = GameConstants.INITIAL_LIVES;
        paddle.reset();
        gameState = GameState.READY;
    }

    @Override
    public Paddle getPaddle() {
        return paddle;
    }

    @Override
    public int getScore() {
        return score;
    }

    @Override
    public int getHighScore() {
        return highScore;
    }

    @Override
    public int getLives() {
        return lives;
    }

    @Override
    public GameState getGameState() {
        return gameState;
    }
}

