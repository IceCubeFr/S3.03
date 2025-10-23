package fr.univlille.iut.s302.I2.labyrinthstory.modele;

import java.io.Serializable;

public class Challenge implements Serializable {
    private Difficulty diff;
    private int score;

    public Challenge(Difficulty diff){
        score = 0;
        this.diff = diff;
    }

    public String getDiff() {
        return this.diff.toString();
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
