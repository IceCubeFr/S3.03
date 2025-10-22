package fr.univlille.iut.s302.I2.labyrinthstory.modele;

public class Utilisateur {
    private final int ID;
    private String nom;
    private int score;
    private int etapeMax;
    private static int cpt = 1;

    public Utilisateur(String nom) {
        this.ID = cpt;
        this.score = 0;
        this.etapeMax = 0;
        this.nom = nom;
        cpt++;
    }

    public int getID() {
        return ID;
    }

    public String getNom() {
        return nom;
    }

    public int getScore() {
        return score;
    }

    public int getEtapeMax() {
        return etapeMax;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setEtapeMax(int etapeMax) {
        this.etapeMax = etapeMax;
    }
}
