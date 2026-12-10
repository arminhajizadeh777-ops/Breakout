package ir.ut.breakout.storage;

/** In-memory high score, lost when the application closes. */
public class InMemoryScoreStorage implements HighScoreStorage {
    private int highScore;

    @Override
    public int loadHighScore() {
        return highScore;
    }

    @Override
    public void saveHighScore(int score) {
        highScore = Math.max(highScore, Math.max(0, score));
    }

    @Override
    public String getModeName() {
        return "RAM";
    }
}
