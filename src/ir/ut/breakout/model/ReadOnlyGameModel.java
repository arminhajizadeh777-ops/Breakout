package ir.ut.breakout.model;

/** The view sees only the exposed state, never the controller's mutating API. */
public interface ReadOnlyGameModel {
    Paddle getPaddle();

    Ball getBall();

    Brick[][] getBricks();

    int getScore();

    int getHighScore();

    int getLives();

    int getRemainingBricks();

    GameState getGameState();

    String getStorageModeName();
}

