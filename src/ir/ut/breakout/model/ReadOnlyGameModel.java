package ir.ut.breakout.model;

/** The view sees only the exposed state, never the controller's mutating API. */
public interface ReadOnlyGameModel {
    Paddle getPaddle();

    int getScore();

    int getHighScore();

    int getLives();

    GameState getGameState();

    // getBall(), getBricks(), getRemainingBricks(), and getStorageModeName()
    // are added as those entities enter the game in later milestones.
}

