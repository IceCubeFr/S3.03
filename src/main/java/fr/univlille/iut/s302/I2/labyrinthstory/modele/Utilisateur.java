package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import java.util.ArrayList;

public class Utilisateur {
    private final int ID;
    private String nom;
    private int score;
    private int etapeMax;
    private static int cpt = 1;

    private ArrayList<Etape> etapes;

    public Utilisateur(String nom) {
        this.ID = cpt;
        this.score = 0;
        this.etapeMax = 1;
        this.nom = nom;
        etapes = new ArrayList<>();
        for(int i = 1; i <= 3; i++){
            etapes.add(new Etape(i));
        }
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

    public ArrayList<Etape> getEtapes() {
        return etapes;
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
