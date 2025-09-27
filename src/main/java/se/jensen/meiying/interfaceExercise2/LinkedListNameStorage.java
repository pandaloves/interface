package se.jensen.meiying.interfaceExercise2;

import java.util.LinkedList;
import java.util.List;

public class LinkedListNameStorage implements NameStorage {
    private List<String> names;

    public LinkedListNameStorage() {
        names = new LinkedList<>();
    }

    @Override
    public void addName(String name) {
        names.add(name);
    }

    public void listNames() {
        if (names.isEmpty()) {
            System.out.println("Det inte finns några namn.");
        } else {
            for (int i = 0; i < names.size(); i++) {
                System.out.println("No." + i + 1 + " name: " + names.get(i));
            }
        }
    }

    public String getName(String name) {
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).equals(name)) {
                return names.get(i);
            }
        }

        return null;
    }
}
