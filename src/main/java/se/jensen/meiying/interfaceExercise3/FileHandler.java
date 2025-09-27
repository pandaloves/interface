package se.jensen.meiying.interfaceExercise3;

public interface FileHandler {
    void writeToFile(String fileName, String content);

    String readFromFile(String fileName);
}
