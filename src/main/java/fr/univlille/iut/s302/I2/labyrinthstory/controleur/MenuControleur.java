package fr.univlille.iut.s302.I2.labyrinthstory.controleur;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.*;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.*;

import java.util.Set;

public class MenuControleur {

    private final Menu modele;
    private final MenuView vue;

    public MenuControleur(Menu modele,  MenuView vue) {
        this.modele = modele;
        this.vue = vue;
    }

    public boolean select(GameMode gm) {
        return modele.select(gm);
    }

    public Set<GameMode> getAllGameModes() {
        return modele.getAllGameModes();
    }
}
