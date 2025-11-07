package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeProgressControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeProgressView;

public class ModeLibre implements GameMode {
    protected Labyrinthe labyrinthe;
    protected LabyView labyView;
    protected LabyrintheControleur labyControleur;
    private int h;
    private int w;
    private double p;

    public void creerLabyrinthe() {
        creerLabyrinthe(15, 10, 0.5);
    }

    public void creerLabyrinthe(int h, int w, double p){
        this.h = h;
        this.w = w;
        this.p = p;
        labyrinthe = new Labyrinthe(h,w,true, this, 1, 1);
        labyrinthe.genererLabyrinthe((int)(p*100));
        labyView = new LabyView();
        labyrinthe.add(labyView);
        labyControleur = new LabyrintheControleur(labyrinthe,labyView);
    }


    public int getH() {
        return h;
    }

    public int getW() {
        return w;
    }

    public double getP() {
        return p;
    }

    public void setH(int h) {
        this.h = h;
    }

    public void setW(int w) {
        this.w = w;
    }

    public void setP(double p) {
        this.p = p;
    }

    public Labyrinthe getLabyrinthe() {
        return labyrinthe;
    }

    public LabyView getLabyView() {
        return labyView;
    }

    public LabyrintheControleur getLabyControleur() {
        return labyControleur;
    }


    @Override
    public void finExec(int score, int etape, int challenge) {
        labyrinthe.genererLabyrinthe((int)(p*100));
        labyControleur.paintLaby();
    }
}
