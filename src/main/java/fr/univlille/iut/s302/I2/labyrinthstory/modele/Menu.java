package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Menu {
    private Map<String, Runnable> gamemodes;

    public Menu() {
        gamemodes = new HashMap<>();
    }

    public void addGameMode(String name, Runnable action) {
        gamemodes.put(name, action);
    }

    public void select(String name) {
        Runnable action = gamemodes.get(name);
        if (action != null) {
            action.run();
        } else {
            return;
        }
    }

    public Set<String> getAllGameModes() {
        return gamemodes.keySet();
    }
}
