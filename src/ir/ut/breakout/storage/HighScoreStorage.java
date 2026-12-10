package ir.ut.breakout.storage;

/** Storage strategy independent of the model and the Swing view. */
public interface HighScoreStorage {
    int loadHighScore();

    void saveHighScore(int score);

    String getModeName();
}
