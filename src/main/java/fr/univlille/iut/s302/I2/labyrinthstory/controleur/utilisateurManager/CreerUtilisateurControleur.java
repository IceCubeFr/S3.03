package fr.univlille.iut.s302.I2.labyrinthstory.controleur.utilisateurManager;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeProgress.ModeProgress;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.utilisateurManager.CreerUtilisateurView;

public class CreerUtilisateurControleur {
    private ModeProgress modele;
    private CreerUtilisateurView vue;

    public CreerUtilisateurControleur(ModeProgress modele, CreerUtilisateurView vue) {
        this.modele = modele;
        this.vue = vue;
        this.vue.setControleur(this);
    }

    public void creerUtilisateur(String nom){modele.creerUtilisateur(nom);}

    public ModeProgress getModele() {return this.modele;}

    public void saveUtilisateur(){modele.saveUtilisateur();};
}
