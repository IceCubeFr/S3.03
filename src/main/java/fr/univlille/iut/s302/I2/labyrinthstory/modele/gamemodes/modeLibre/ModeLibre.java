package fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeLibre;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.labyrinthe.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.GameMode;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheDisplay.Labyrinthe;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheGeneration.LabyGen;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheGeneration.RandomGen;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.labyrintheDisplay.LabyView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.labyrintheDisplay.LabyrintheObserver;

import java.util.ArrayList;

public class ModeLibre implements GameMode {
    public static final String LIBRE_IMAGE_PATH = "file:src/main/resources/img/plan_de_travail.png";

    protected Labyrinthe labyrinthe;
    protected LabyView labyView;
    protected LabyrintheControleur labyControleur;
    private LabyGen generator;
    private int h;
    private int w;
    private double p;
    private int time;

    public void creerLabyrinthe() {
        creerLabyrinthe(15, 10, 0.5, new RandomGen());
    }

    public void creerLabyrinthe(int h, int w, double p, LabyGen generator){
        this.h = h;
        this.w = w;
        this.p = p;
        this.time = 0;
        this.generator = generator;
        this.labyrinthe = generator.generate(this.p, this.h, this.w, true, this, -1, 0, new ArrayList<LabyrintheObserver>());
    }

    public void show() {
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
        this.labyrinthe = this.generator.generate(this.p, this.h, this.w, true, this, -1, 0, this.labyrinthe.getObservateurs());
        labyControleur.setModele(this.labyrinthe);
        labyControleur.setPos(this.labyrinthe.getEntree());
        labyControleur.paintLaby();
    }

    @Override
    public String getPicturePath() {
        return LIBRE_IMAGE_PATH;
    }

    @Override
    public String getName() {
        return "Mode Libre";
    }

    @Override
    public void tick(int time) {
        this.time = time;
    }


}
