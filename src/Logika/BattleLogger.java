package Logika;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class BattleLogger implements AutoCloseable {
    private final BufferedWriter writer;

    public BattleLogger(String fileName) throws IOException {
        this.writer = new BufferedWriter(new FileWriter(fileName, true));
    }

    public void log(String message) throws IOException {
        writer.write(LocalDateTime.now() + " - " + message);
        writer.newLine();
    }

    @Override
    public void close() throws IOException {
        if (writer != null) {
            writer.close();
        }

    }
}
