package fr.univlille.iut.s302.I2.labyrinthstory.modele;

public class Challenge {
    private String title;
    private String desc;
    private int etape;
    private Difficulty diff;
    private Labyrinthe lab;

    public Challenge(String title, String desc, int etape, Difficulty diff, int length, int width, boolean canSeeAll){
        this.title = title;
        this.desc = desc;
        this.etape = etape;
        this.diff = diff;
        this.lab =  new Labyrinthe(length, width, canSeeAll);
    }

    public String getTitle() {
        return title;
    }

    public String getDesc() {
        return desc;
    }

    public int getEtape() {
        return etape;
    }

    public String getDiff() {
        return this.diff.toString();
    }

    public Labyrinthe getLab() {
        return lab;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setEtape(int etape) {
        this.etape = etape;
    }

    public void setDiff(Difficulty diff) {
        this.diff = diff;
    }
}
