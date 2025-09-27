package se.jensen.meiying.interfaceExercise3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class ModernFileHandler implements FileHandler {

    @Override
    public void writeToFile(String fileName, String content) {
        try {
            Path path = Path.of(fileName);
            Files.writeString(
                    path,
                    content + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND

            );
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String readFromFile(String fileName) {
        try {
            Path path = Path.of(fileName);
            if (Files.exists(path)) {
                List<String> lines = Files.readAllLines(path);
                StringBuilder sb = new StringBuilder();
                for (String line : lines) {
                    sb.append(line).append(System.lineSeparator());
                }
                return sb.toString();
            } else {
                return "File not found.";
            }
        } catch (IOException e) {
            e.printStackTrace();
            return "Error about reading file.";
        }
    }
}
