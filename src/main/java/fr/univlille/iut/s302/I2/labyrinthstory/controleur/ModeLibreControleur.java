package fr.univlille.iut.s302.I2.labyrinthstory.controleur;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeLibre;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeLibreView;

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
    public void creerLabyrinth(int l, int w, double p){
        modele.creerLabyrinthe(l, w, p);
    }

    public void setValues(int l, int w,double p){
        modele.setL(l);
        modele.setW(w);
        modele.setP(p);
    }
}
