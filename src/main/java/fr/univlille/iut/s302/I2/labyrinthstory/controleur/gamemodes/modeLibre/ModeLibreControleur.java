package fr.univlille.iut.s302.I2.labyrinthstory.controleur.gamemodes.modeLibre;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeLibre.ModeLibre;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheGeneration.LabyGen;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeLibre.ModeLibreView;

public class ModeLibreControleur {
    private ModeLibre modele;
    private ModeLibreView vue;

    public ModeLibreControleur(ModeLibre modele, ModeLibreView vue) {
        this.modele = modele;
        this.vue = vue;
        this.vue.setControleur(this);
    }

    public void creerLabyrinth(){
        modele.creerLabyrinthe();
    }
    public void creerLabyrinth(int h, int w, double p, LabyGen generator){
        modele.creerLabyrinthe(h, w, p, generator);
    }

    public void show() {
        modele.show();
    }

    public void setValues(int l, int w,double p){
        modele.setH(l);
        modele.setW(w);
        modele.setP(p);
    }
}
