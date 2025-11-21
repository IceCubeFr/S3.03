package fr.univlille.iut.s302.I2.labyrinthstory.controleur.menuprincipal;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.*;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.GameMode;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.*;

import java.util.List;

/**
 * Contrôleur du menu principal effectuant le lien entre la vue et le modèle
 */
public class MenuControleur {

    private final Menu modele;
    private final MenuView vue;

    /**
     * Constructeur unique liant le modèle à la vue
     * @param modele Objet Menu stockant les modes de jeu
     * @param vue Affichage du menu principal
     */
    public MenuControleur(Menu modele,  MenuView vue) {
        this.modele = modele;
        this.vue = vue;
    }

    /**
     * Sélectionne le mode de jeu passé en paramètre et lance les actions mises dans la lambda expression à l'enregistrement du mode. Renvoie true si le mode de jeu existe bien, false sinon.
     *  @param gm Mode de jeu à exécuter
     *  @return L'action a bien été effectuée
     */
    public boolean select(GameMode gm) {
        return modele.select(gm);
    }

    /**
     * Récupère tous les modes de jeux enregistrés au lancement du jeu
     * @return Set des modes de jeux
     */
    public List<GameMode> getAllGameModes() {
        return modele.getAllGameModes();
    }
}
