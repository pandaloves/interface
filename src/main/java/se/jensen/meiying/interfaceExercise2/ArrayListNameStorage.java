package se.jensen.meiying.interfaceExercise2;

import java.util.ArrayList;
import java.util.List;

public class ArrayListNameStorage implements NameStorage {
    private List<String> names;

    public ArrayListNameStorage() {
        names = new ArrayList<>();
    }

    @Override
    public void addName(String name) {
        names.add(name);
    }

    @Override
    public void listNames() {
        if (names.isEmpty()) {
            System.out.println("There is no name.");
        } else {
            for (String n : names) {
                System.out.println(n);
            }
        }
    }

    @Override
    public String getName(String name) {
        for (String n : names) {
            if (n.equals(name)) {
                return n;
            }
        }
        return null;
    }
}
