package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.LabyrintheObserver;

import java.util.ArrayList;

public class ModeLimiteTime implements GameMode {

    private Labyrinthe labyrinthe;
    private LabyView labyView;
    private LabyrintheControleur labyControleur;

    private int h = 20;
    private int w = 20;

    // Labyrinthe parfait → p ignorée mais conservée pour compatibilité
    private final double p = 0.5;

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
        creerLabyrinthe(h, w, new LabyParfait());
    }

    public void creerLabyrinthe(int h, int w, LabyGen generator) {
        this.h = h;
        this.w = h;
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

        labyView = new LabyView(true, this.getTempsLimite());
        labyrinthe.add(labyView);
        labyControleur = new LabyrintheControleur(labyrinthe, labyView);
    }

    @Override
    public void finExec(int score, int etape, int challenge) {

        if (score == 0) {
            tempsEcoule = true;
            System.out.println("Le temps est écoulé !");
        } else {
            tempsEcoule = false;
            System.out.println("Labyrinthe terminé avant la fin du temps !");
        }
        LabyParfait lp = new LabyParfait();

        this.labyrinthe = lp.generate(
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

    @Override
    public void tick(int time) {
        if (time <= 0) {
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
