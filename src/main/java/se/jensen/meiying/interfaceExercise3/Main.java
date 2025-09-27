package se.jensen.meiying.interfaceExercise3;

public class Main {
    public static void main(String[] args) {
        FileHandler handler = new ModernFileHandler();

        handler.writeToFile("example.txt", "Hello world!");
        handler.writeToFile("example.txt", "This is a test with FileHandler.");

        System.out.println("Content in the file:");
        System.out.println(handler.readFromFile("example.txt"));
    }
}
