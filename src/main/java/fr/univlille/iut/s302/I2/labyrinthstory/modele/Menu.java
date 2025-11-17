package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Menu {
    private final Map<GameMode, Runnable> gamemodes;

    public Menu() {
        gamemodes = new HashMap<>();
    }

    /**
     * Ajouter un mode de jeu et l'action qui devra être effectuée s'il est sélectionné
     * @param gm Mode de jeu
     * @param action Actions à effectuer
     */
    public void addGameMode(GameMode gm, Runnable action) {
        gamemodes.put(gm, action);
    }

    /**
     * Sélectionne le mode de jeu passé en paramètre et lance les actions mises dans la lambda expression à l'enregistrement du mode. Renvoie true si le mode de jeu existe bien, false sinon.
     * @param gm Mode de jeu à exécuter
     * @return L'action a bien été effectuée
     */
    public boolean select(GameMode gm) {
        Runnable action = gamemodes.get(gm);
        if (action != null) {
            action.run();
            return true;
        }
        return false;
    }

    /**
     * Récupère tous les modes de jeux enregistrés au lancement du jeu
     * @return Set des modes de jeux
     */
    public Set<GameMode> getAllGameModes() {
        return gamemodes.keySet();
    }
}
