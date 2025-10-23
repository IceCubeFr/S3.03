package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import java.io.Serializable;

public class Etape implements Serializable {
    private int numEtape;

    private Challenge[] challenges = new Challenge[3];

    public Etape(int numEtape) {
        this.numEtape = numEtape;
        challenges[0] = new Challenge(Difficulty.EASY);
        challenges[1] = new Challenge(Difficulty.MEDIUM);
        challenges[2] = new Challenge(Difficulty.HARD);
    }

    public int getNumEtape() {
        return numEtape;
    }

    public void setNumEtape(int numEtape) {
        this.numEtape = numEtape;
    }

    public int getScore(int challenge){
        return challenges[challenge].getScore();
    }
}
