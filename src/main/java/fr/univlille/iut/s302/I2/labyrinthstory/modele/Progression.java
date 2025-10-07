package fr.univlille.iut.s302.I2.labyrinthstory.modele;

public class Progression {
    private int essais;
    private boolean termine;
    private Challenge challenge;

    public Progression(int essais, boolean termine, Challenge challenge){
        this.essais = essais;
        this.termine = termine;
        this.challenge = challenge;
    }

    public int getEssais() {
        return essais;
    }

    public boolean isTermine() {
        return termine;
    }

    public Challenge getChallenge() {
        return challenge;
    }
}
