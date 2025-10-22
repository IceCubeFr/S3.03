package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ChargerUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.CreerUtilisateurControleur;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class ChargerUtilisateurView extends Stage {
    private ChargerUtilisateurControleur controleur;
    private HBox conteneurPrincipal = new HBox();

    public ChargerUtilisateurView(){

        this.setScene(new Scene(conteneurPrincipal,300,50));
        this.setTitle("Charger utilisateur");
        this.show();
    }

    public void setControleur(ChargerUtilisateurControleur controleur){this.controleur=controleur;}
}
