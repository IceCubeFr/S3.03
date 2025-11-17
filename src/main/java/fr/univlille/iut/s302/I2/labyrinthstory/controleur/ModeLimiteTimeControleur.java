package fr.univlille.iut.s302.I2.labyrinthstory.controleur;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.*;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeLimiteTimeView;

public class ModeLimiteTimeControleur {

    private final ModeLimiteTime modele;
    private final ModeLimiteTimeView vue;

    public ModeLimiteTimeControleur(ModeLimiteTime modele, ModeLimiteTimeView vue) {
        this.modele = modele;
        this.vue = vue;
        this.vue.setControleur(this);
    }

    public ModeLimiteTime getModele() {
        return modele;
    }

    public void creerLabyrinthe() {
        modele.creerLabyrinthe();
        vue.paintLaby();
    }

    public void creerLabyrinthe(int h, int w, LabyGen generator) {
        modele.creerLabyrinthe(h, w, generator);
        vue.paintLaby();
    }

    public void appliquerDifficulte(DifficultyStrategy strategy) {
        modele.setDifficulty(strategy);
    }

    public void tick() {
        modele.tick();
    }
}
