package ir.ut.breakout.model;

import ir.ut.breakout.config.GameConstants;
import ir.ut.breakout.storage.FileScoreStorage;
import ir.ut.breakout.storage.HighScoreStorage;
import ir.ut.breakout.storage.InMemoryScoreStorage;

/** Owns gameplay state; the view cannot change it through ReadOnlyGameModel. */
public class GameModel implements ReadOnlyGameModel {
    private final Paddle paddle;
    private final Ball ball;
    private final Brick[][] bricks;
    private HighScoreStorage highScoreStorage;
    private int score;
    private int highScore;
    private int lives;
    private int remainingBricks;
    private GameState gameState;

    public GameModel() {
        paddle = new Paddle();
        ball = new Ball();
        bricks = new Brick[GameConstants.BRICK_ROWS][GameConstants.BRICK_COLS];
        highScoreStorage = new InMemoryScoreStorage();
        highScore = highScoreStorage.loadHighScore();
        resetGame();
    }

    /** Keep the high score while returning the playfield to the start. */
    public void resetGame() {
        saveRecord();
        score = 0;
        lives = GameConstants.INITIAL_LIVES;
        initializeBricks();
        resetBallAndPaddle();
        gameState = GameState.READY;
    }

    private void initializeBricks() {
        for (int row = 0; row < GameConstants.BRICK_ROWS; row++) {
            for (int col = 0; col < GameConstants.BRICK_COLS; col++) {
                double x = GameConstants.BRICK_START_X + col * GameConstants.BRICK_STEP_X;
                double y = GameConstants.BRICK_START_Y + row * GameConstants.BRICK_STEP_Y;
                bricks[row][col] = row < GameConstants.BRICK_STRONG_ROWS
                        ? new StrongBrick(x, y, row, col)
                        : new Brick(x, y, row, col);
            }
        }
        remainingBricks = GameConstants.BRICK_ROWS * GameConstants.BRICK_COLS;
    }

    /** A destroyed brick awards points once; a new record is tracked immediately. */
    public void addScore(int points) {
        if (points < 0) {
            throw new IllegalArgumentException("Score increment cannot be negative");
        }
        score += points;
        if (score > highScore) {
            highScore = score;
            if (highScoreStorage instanceof InMemoryScoreStorage) {
                highScoreStorage.saveHighScore(highScore);
            }
        }
    }

    public void decrementRemainingBricks() {
        if (remainingBricks > 0) {
            remainingBricks--;
            if (remainingBricks == 0 && gameState == GameState.RUNNING) {
                gameState = GameState.VICTORY;
                saveRecord();
            }
        }
    }

    /** Switch between RAM and file without losing the best record. */
    public void toggleStorageStrategy() {
        saveRecord();
        HighScoreStorage nextStorage = highScoreStorage instanceof InMemoryScoreStorage
                ? new FileScoreStorage() : new InMemoryScoreStorage();
        int best = Math.max(highScore, nextStorage.loadHighScore());
        nextStorage.saveHighScore(best);
        highScore = best;
        highScoreStorage = nextStorage;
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
            saveRecord();
        }
    }

    public void saveRecord() {
        if (highScore > 0) {
            highScoreStorage.saveHighScore(highScore);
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
    public Brick[][] getBricks() {
        return bricks;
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
    public int getRemainingBricks() {
        return remainingBricks;
    }

    @Override
    public GameState getGameState() {
        return gameState;
    }

    @Override
    public String getStorageModeName() {
        return highScoreStorage.getModeName();
    }
}

