package fr.univlille.iut.s302.I2.labyrinthstory.controleur.utilisateurManager;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeProgress.ModeProgress;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.utilisateurManager.ChoisirUtilisateurView;

public class ChoisirUtilisateurControleur {
    private ModeProgress modele;
    private ChoisirUtilisateurView vue;

    public ChoisirUtilisateurControleur(ModeProgress modele, ChoisirUtilisateurView vue) {
        this.modele = modele;
        this.vue = vue;
        this.vue.setControleur(this);
    }

    public ModeProgress getModele() {return this.modele;}
}
