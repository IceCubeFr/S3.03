package fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeProgress;


import java.io.Serializable;

/**
 * Represents a challenge in the game.
 * Each challenge has a {@link Difficulty} level and a score.
 */
public class Challenge implements Serializable {
    private Difficulty diff;
    private int score;


        /**
     * Constructs a new {@code Challenge} with a given difficulty.
     * The score is initialized to zero.
     *
     * @param diff the difficulty level of the challenge
     */
    public Challenge(Difficulty diff){
        score = -1;
        this.diff = diff;
    }

        /**
     * Returns the difficulty of this challenge as a string.
     *
     * @return the difficulty level as a string
     */
    public String getDiff() {
        return this.diff.toString();
    }



    /**
     * Returns the score obtained for this challenge.
     *
     * @return the challenge score
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets the score for this challenge.
     *
     * @param score the new score
     */
    public void setScore(int score) {
        this.score = score;
    }

    
}
