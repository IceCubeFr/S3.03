package fr.univlille.iut.s302.I2.labyrinthstory.modele;

public class Utilisateur {
    static int cpt = 0;
    private final int ID;

    private int score;
    private String nom;

    public Utilisateur(String nom){
        cpt++;
        this.ID = cpt;
        this.nom = nom;
        this.score = 0;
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

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
