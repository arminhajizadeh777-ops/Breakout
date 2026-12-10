package ir.ut.breakout.storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.Objects;

/** Text-file score storage with safe reads and a temporary-file write. */
public class FileScoreStorage implements HighScoreStorage {
    private final Path file;

    public FileScoreStorage() {
        this(Paths.get("highscore.txt"));
    }

    /** Path injection makes this strategy easy to test without touching the real score. */
    public FileScoreStorage(Path file) {
        this.file = Objects.requireNonNull(file, "file").toAbsolutePath();
    }

    @Override
    public int loadHighScore() {
        try {
            int stored = Integer.parseInt(
                    Files.readString(file, StandardCharsets.UTF_8).trim());
            return Math.max(0, stored);
        } catch (IOException | NumberFormatException exception) {
            return 0;
        }
    }

    @Override
    public void saveHighScore(int score) {
        int best = Math.max(loadHighScore(), Math.max(0, score));
        Path temporary = null;
        try {
            Path parent = file.getParent();
            Files.createDirectories(parent);
            temporary = Files.createTempFile(parent, "highscore-", ".tmp");
            Files.writeString(temporary, Integer.toString(best),
                    StandardCharsets.UTF_8,
                    StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
            try {
                Files.move(temporary, file,
                        StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException exception) {
                Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException exception) {
            System.err.println("Could not save high score: " + exception.getMessage());
        } finally {
            if (temporary != null) {
                try {
                    Files.deleteIfExists(temporary);
                } catch (IOException ignored) {
                    // Best effort: removing an already moved file is harmless.
                }
            }
        }
    }

    @Override
    public String getModeName() {
        return "FILE";
    }
}
