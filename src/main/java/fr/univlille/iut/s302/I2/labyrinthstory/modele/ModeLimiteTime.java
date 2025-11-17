package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;

import java.util.ArrayList;

public class ModeLimiteTime implements GameMode {

    private Labyrinthe labyrinthe;
    private LabyView labyView;
    private LabyrintheControleur labyControleur;

    private int h = 15;
    private int w = 10;

    // Labyrinthe parfait → p ignorée mais conservée pour compatibilité
    private final double p = 0.0;

    // Difficulté (STRATEGY)
    public DifficultyStrategy difficulty;

    // Temps
    private int tempsLimite;
    private int tempsRestant;
    private boolean tempsEcoule = false;

    public ModeLimiteTime() {
        setDifficulty(DifficultyStrategies.FACILE());
    }

    public void setDifficulty(DifficultyStrategy difficulty) {
        this.difficulty = difficulty;
        this.tempsLimite = difficulty.getTempsLimite();
        this.tempsRestant = tempsLimite;
    }

    public void creerLabyrinthe() {
        creerLabyrinthe(h, w, new RandomGen());
    }

    public void creerLabyrinthe(int h, int w, LabyGen generator) {
        this.h = h;
        this.w = w;
        this.tempsRestant = tempsLimite;

        this.labyrinthe = generator.generate(
                this.p,
                this.h,
                this.w,
                true,
                this,
                -1,
                0,
                new ArrayList<LabyrintheObserver>()
        );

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
            System.out.println("Labyrinthe terminé avant la fin du temps !");
        }

        RandomGen rg = new RandomGen();

        this.labyrinthe = rg.generate(
                this.p,
                this.h,
                this.w,
                true,
                this,
                -1,
                0,
                this.labyrinthe.getObservateurs()
        );

        labyControleur.setModele(this.labyrinthe);
        labyControleur.paintLaby();

        this.tempsRestant = tempsLimite;
    }

    @Override
    public String getPicturePath() {
        return "file:src/main/resources/img/LimitTime.png";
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
            finExec(0, 0, 0);
        }
    }
    public int getTempsRestant()   { return tempsRestant; }
    public int getTempsLimite()    { return tempsLimite; }
    public boolean isTempsEcoule() { return tempsEcoule; }

    public Labyrinthe getLabyrinthe()         { return labyrinthe; }
    public LabyView getLabyView()             { return labyView; }
    public LabyrintheControleur getLabyControleur() { return labyControleur; }
}
