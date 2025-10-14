package fr.univlille.iut.s302.I2.labyrinthstory.modele;

public class Etape {
    private int numEtape;

    private Challenge[] challenges = new Challenge[3];

    public Etape(int numEtape) {
        this.numEtape = numEtape;
    }

    public int getNumEtape() {
        return numEtape;
    }

    public void setNumEtape(int numEtape) {
        this.numEtape = numEtape;
    }

    public void setChallenges(int etape){

    }
}
