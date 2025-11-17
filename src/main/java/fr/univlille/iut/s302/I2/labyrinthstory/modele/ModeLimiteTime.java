package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;

import java.util.ArrayList;

public class ModeLimiteTime implements GameMode {

    private Labyrinthe labyrinthe;
    private LabyView labyView;
    private LabyrintheControleur labyControleur;

    private int h;
    private int w;
    private double p;

    private int tempsLimite;
    private int tempsRestant;
    private boolean tempsEcoule = false;

    public ModeLimiteTime() {
        this.h = 15;
        this.w = 10;
        this.p = 0.5;
        this.tempsLimite = 60;
    }

    public void creerLabyrinthe() {
        creerLabyrinthe(h, w, p, new RandomGen(), tempsLimite);
    }

    public void creerLabyrinthe(int h, int w, double p, LabyGen generator, int tempsLimite){
        this.h = h;
        this.w = w;
        this.p = p;
        this.tempsLimite = tempsLimite;
        this.tempsRestant = tempsLimite;

        this.labyrinthe = generator.generate(this.p, this.h, this.w, true, this, -1, 0, new ArrayList<LabyrintheObserver>());

        labyView = new LabyView();
        labyrinthe.add(labyView);

        labyControleur = new LabyrintheControleur(labyrinthe, labyView);
    }


    @Override
    public void finExec(int score, int etape, int challenge) {

        if (tempsRestant <= 0) {
            tempsEcoule = true;
            System.out.println("Le temps est écoulé !");
        } else {
            tempsEcoule = false;
            System.out.println("Labyrinthe fini avant la fin du temps !");
        }

        RandomGen rg = new RandomGen();
        this.labyrinthe = rg.generate(this.p, this.h, this.w, true, this, -1, 0, this.labyrinthe.getObservateurs());
        labyControleur.setModele(this.labyrinthe);
        labyControleur.paintLaby();
        this.tempsRestant = tempsLimite;
    }

    @Override
    public String getPicturePath() {
        return "Limited Time";
    }

    @Override
    public String getName() {
        return "Limited Time";
    }

    public void tick() {
        if (tempsRestant > 0) {
            tempsRestant--;
        }
        if (tempsRestant == 0) {
            finExec(0,0,0);
        }
    }


    public int getTempsRestant() {
        return tempsRestant;
    }

    public int getTempsLimite() {
        return tempsLimite;
    }

    public boolean isTempsEcoule() {
        return tempsEcoule;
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
}
