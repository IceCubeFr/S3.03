package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeProgressControleur;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class UtilisateurView extends Stage {
    private ModeProgressControleur controleur;
    private HBox conteneurPrincipal = new HBox();

    public UtilisateurView(){


        this.setScene(new Scene(conteneurPrincipal,300,300));
        this.setTitle("Utilisateur");
        this.show();
    }

    public void setControleur(ModeProgressControleur controleur){this.controleur=controleur;}
}
