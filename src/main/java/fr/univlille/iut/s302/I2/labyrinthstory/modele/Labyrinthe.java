package fr.univlille.iut.s302.I2.labyrinthstory.modele;

public class Labyrinthe {
    private boolean[][] laby;
    private int length;
    private int width;
    private boolean canSeeAll;

    public Labyrinthe(int length, int width, boolean canSeeAll){
        this.length = length;
        this.width = width;
        this.canSeeAll = canSeeAll;
        this.laby = new boolean[length][width];
    }

    public int getLength() {
        return length;
    }

    public int getWidth() {
        return width;
    }

    public boolean[][] getLaby() {
        return laby;
    }

    public boolean isCanSeeAll() {
        return canSeeAll;
    }

    public void setWidth(int width) {
        this.width = width;
        this.laby = new  boolean[this.getLength()][width];
    }

    public void setLength(int length) {
        this.length = length;
        this.laby = new  boolean[length][this.getWidth()];
    }

    public void setLaby(int length, int width) {
        this.laby = new boolean[length][width];
        this.length = length;
        this.width = width;
    }

    public void play(){}

}
