package fr.univlille.iut.s302.I2.labyrinthstory.modele;

public enum Difficulty {
    EASY(0.2),
    MEDIUM(0.3),
    HARD(0.5);

    public final double pourcentage;

    Difficulty(double pourcentage){
        this.pourcentage = pourcentage;
    }

    public String toString(){
        return "" + this;
    }
}
