package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ChargerUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ChoisirUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.CreerUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeProgressControleur;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class ChoisirUtilisateurView extends Stage {
    private ChoisirUtilisateurControleur controleur;
    private HBox conteneurPrincipal = new HBox();

    public ChoisirUtilisateurView(){
        Button buttonNouvelUtilisateur = new Button("Nouvelle utilisateur");
        buttonNouvelUtilisateur.setOnAction(e -> {
            CreerUtilisateurView cuv = new CreerUtilisateurView();
            CreerUtilisateurControleur cuc = new CreerUtilisateurControleur(controleur.getModele(), cuv);
            this.close();
        });

        Button buttonChargerUtilisateur = new Button("Charger utilisateur");
        buttonChargerUtilisateur.setOnAction(e -> {
            ChargerUtilisateurView cuv = new ChargerUtilisateurView();
            ChargerUtilisateurControleur cuc = new ChargerUtilisateurControleur(controleur.getModele(), cuv);
            this.close();
        });

        conteneurPrincipal.getChildren().addAll(buttonNouvelUtilisateur,buttonChargerUtilisateur);
        this.setScene(new Scene(conteneurPrincipal,300,50));
        this.setTitle("Utilisateur");
        this.show();
    }

    public void setControleur(ChoisirUtilisateurControleur controleur){this.controleur=controleur;}
}
