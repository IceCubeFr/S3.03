package fr.univlille.iut.s302.I2.labyrinthstory.controleur.utilisateurManager;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeProgress.ModeProgress;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.utilisateurManager.ChargerUtilisateurView;

public class ChargerUtilisateurControleur {
    private ModeProgress modele;
    private ChargerUtilisateurView vue;

    public ChargerUtilisateurControleur(ModeProgress modele, ChargerUtilisateurView vue) {
        this.modele = modele;
        this.vue = vue;
        this.vue.setControleur(this);
    }

    public ModeProgress getModele() {return this.modele;}

    public void chargerUtilisateur(String pseudo) {
        try {
            modele.chargerUtilisateur(pseudo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
