package fr.univlille.iut.s302.I2.labyrinthstory.controleur;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeLibre;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeProgress;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeLibreView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeProgressObserver;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeProgressView;

public class ModeProgressControleur {
    private ModeProgress modele;
    private ModeProgressView vue;

    public ModeProgressControleur(ModeProgress modele, ModeProgressView vue) {
        this.modele = modele;
        this.vue = vue;
        this.vue.setControleur(this);
    }

    public void creerLabyrinth(int l, int w, double p,int e, int c){
        modele.creerLabyrinthe(l, w, p, e, c);
    }

    public void chargerLabyrinth(String laby) {modele.chargerLabyrinthe(laby);}
}
