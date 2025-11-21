package fr.univlille.iut.s302.I2.labyrinthstory.controleur.gamemodes.modeProgress;


import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeProgress.ModeProgress;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeProgress.ModeProgressView;

public class ModeProgressControleur {
    private ModeProgress modele;
    private ModeProgressView vue;

    public ModeProgressControleur(ModeProgress modele, ModeProgressView vue) {
        this.modele = modele;
        this.vue = vue;
        this.vue.setControleur(this);
    }

    public void creerLabyrinth(int l, int w, double p,int e, int c ,boolean r){
        modele.creerLabyrinthe(l, w, p, e, c, r);
    }

    public void chargerLabyrinth(String laby) {modele.chargerLabyrinthe(laby);}
}
