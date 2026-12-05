package ir.ut.breakout.model;

import ir.ut.breakout.config.GameConstants;

/** Owns gameplay state; the view cannot change it through ReadOnlyGameModel. */
public class GameModel implements ReadOnlyGameModel {
    private final Paddle paddle;
    private final Ball ball;
    private int score;
    private int highScore;
    private int lives;
    private GameState gameState;

    public GameModel() {
        paddle = new Paddle();
        ball = new Ball();
        resetGame();
    }

    /** Keep the high score while returning the playfield to the start. */
    public void resetGame() {
        score = 0;
        lives = GameConstants.INITIAL_LIVES;
        resetBallAndPaddle();
        gameState = GameState.READY;
    }

    /** Return the ball to its launch position at the centre of the paddle. */
    public void resetBallAndPaddle() {
        paddle.reset();
        ball.attachToPaddle(paddle);
    }

    /** The bottom boundary costs one life; the third miss ends the game. */
    public void loseLife() {
        if (gameState != GameState.RUNNING || lives <= 0) {
            return;
        }

        lives--;
        if (lives > 0) {
            resetBallAndPaddle();
            gameState = GameState.READY;
        } else {
            gameState = GameState.GAME_OVER;
        }
    }

    public void setGameState(GameState state) {
        if (state == null) {
            throw new IllegalArgumentException("Game state cannot be null");
        }
        gameState = state;
    }

    @Override
    public Paddle getPaddle() {
        return paddle;
    }

    @Override
    public Ball getBall() {
        return ball;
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

