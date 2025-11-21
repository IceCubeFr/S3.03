package fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeProgress;


/**
 * Enum representing the different difficulty levels
 * available for challenges in the game.
 */
public enum Difficulty {
    EASY(0.2),
    MEDIUM(0.3),
    HARD(0.5);

    public final double pourcentage;

    Difficulty(double pourcentage){
        this.pourcentage = pourcentage;
    }

}
