package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.ModeLibreView;

import java.util.ArrayList;

public class ModeLibre {
    protected Labyrinthe labyrinthe;
    protected LabyView labyView;
    protected LabyrintheControleur labyControleur;
    private int l;
    private int w;
    private double p;
    private ArrayList<ModeLibreView> observateurs = new ArrayList<>();

    public void creerLabyrinthe() {
        creerLabyrinthe(15, 10, 0.5);
    }

    public void creerLabyrinthe(int l, int w, double p){
        this.l = l;
        this.w = w;
        this.p = p;
        labyrinthe = new Labyrinthe(l,w,true);
        labyView = new LabyView();
        labyrinthe.add(labyView);
        labyrinthe.setTestLabyrinthe();
        labyControleur = new LabyrintheControleur(labyrinthe,labyView);
    }

    public void add(ModeLibreView o) {
        observateurs.add(o);
    }

    public void remove(ModeLibreView o) {
        observateurs.remove(o);
    }

    protected void notifyObservers(){
        for(ModeLibreView d: observateurs){
            d.update(this);
        }
    }

    public int getL() {
        return l;
    }

    public int getW() {
        return w;
    }

    public double getP() {
        return p;
    }

    public void setL(int l) {
        this.l = l;
    }

    public void setW(int w) {
        this.w = w;
    }

    public void setP(double p) {
        this.p = p;
    }
}
