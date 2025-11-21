package fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeLimiteTime;

public enum Difficulty {
    FACILE(60),
    MOYEN(45),
    DIFFICILE(30);

    private int temps;

    private Difficulty(int temps) {
        this.temps = temps;
    }
    public int getTemps() {
        return temps;
    }
}
