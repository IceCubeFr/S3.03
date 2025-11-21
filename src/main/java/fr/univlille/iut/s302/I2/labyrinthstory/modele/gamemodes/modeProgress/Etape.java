package fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeProgress;


import java.io.Serializable;

/**
     * Represents a single stage (étape) in the game.
     * Each stage contains three {@link Challenge} objects of increasing difficulty.
     */
public class Etape implements Serializable {
    private int numEtape;

    private Challenge[] challenges = new Challenge[3];


    /**
     * Constructs a new {@code Etape} with a given number.
     * Initializes its challenges with predefined difficulty levels.
     *
     * @param numEtape the number of the stage
     */
    public Etape(int numEtape) {
        this.numEtape = numEtape;
        challenges[0] = new Challenge(Difficulty.EASY);
        challenges[1] = new Challenge(Difficulty.MEDIUM);
        challenges[2] = new Challenge(Difficulty.HARD);
    }

    /**
     * Returns the number of this stage.
     *
     * @return the stage number
     */
    public int getNumEtape() {
        return numEtape;
    }


    /**
     * Sets the number of this stage.
     *
     * @param numEtape the new stage number
     */
    public void setNumEtape(int numEtape) {
        this.numEtape = numEtape;
    }


    /**
     * Returns all challenges associated with this stage.
     *
     * @return an array of {@link Challenge}
     */
    public int getScore(int challenge){
        return challenges[challenge].getScore();
    }

    public void setChallengeScore(int challenge, int score){
        challenges[challenge].setScore(score);
    }
}
