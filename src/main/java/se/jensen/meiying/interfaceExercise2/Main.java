package se.jensen.meiying.interfaceExercise2;

public class Main {
    public static void main(String[] args) {
        ArrayListNameStorage names1 = new ArrayListNameStorage();
        LinkedListNameStorage names2 = new LinkedListNameStorage();

        names1.addName("John Doe");
        names1.addName("Mary Smith");
        names1.addName("Tom Brown");
        names1.listNames();
        names1.getName("John Doe");

        names2.addName("Perl Miller");
        names2.addName("Jane Davis");
        names2.addName("Boo Williams");
        names2.listNames();
        names2.getName("John Doe");

        NameStorage storage = new FileNameStorage("names.txt");

        storage.addName("June");
        storage.addName("Emil");

        System.out.println("Alla namn:");
        storage.listNames();

        System.out.println(storage.getName("June"));
        System.out.println(storage.getName("Jane"));
    }
}
