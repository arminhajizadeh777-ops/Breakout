package ir.ut.breakout.model;

/** The view sees only the exposed state, never the controller's mutating API. */
public interface ReadOnlyGameModel {
    Paddle getPaddle();

    Ball getBall();

    int getScore();

    int getHighScore();

    int getLives();

    GameState getGameState();

    // getBricks(), getRemainingBricks(), and getStorageModeName() are added
    // when the relevant features arrive in subsequent milestones.
}

