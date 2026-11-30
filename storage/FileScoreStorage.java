
package breakout.storage;

import java.io.*;
import java.nio.file.*;

public class FileScoreStorage implements HighScoreStorage {

    private final String fileName = "highscore.txt";

    @Override
    public int loadHighScore() {
        try {
            if (!Files.exists(Path.of(fileName))) {
                return 0;
            }

            String text = Files.readString(Path.of(fileName)).trim();
            return Integer.parseInt(text);

        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public void saveHighScore(int score) {
        try {
            Files.writeString(Path.of(fileName), String.valueOf(score));
        } catch (IOException e) {
            System.out.println("Could not save high score.");
        }
    }
}
