package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Menu {
    private Map<GameMode, Runnable> gamemodes;

    public Menu() {
        gamemodes = new HashMap<>();
    }

    public void addGameMode(GameMode gm, Runnable action) {
        gamemodes.put(gm, action);
    }

    public void select(GameMode gm) {
        Runnable action = gamemodes.get(gm);
        if (action != null) {
            action.run();
        } else {
            return;
        }
    }

    public Set<GameMode> getAllGameModes() {
        return gamemodes.keySet();
    }
}
