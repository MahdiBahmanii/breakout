
package breakout.storage;

import java.io.*;
import java.nio.file.*;

public class FileScoreStorage implements HighScoreStorage {

private final Path filePath = Path.of("C:\\Users\\mahba\\Desktop\\ma\\breakout\\highscore.txt");

    @Override
    public int loadHighScore() {
        try {
            if (!Files.exists(filePath)) {
                return 0;
            }

            String text = Files.readString(filePath).trim();
            return Integer.parseInt(text);

        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public void saveHighScore(int score) {
        try {
            Files.writeString(filePath, String.valueOf(score));
        } catch (IOException e) {
            System.out.println("Could not save high score.");
        }
    }
}
