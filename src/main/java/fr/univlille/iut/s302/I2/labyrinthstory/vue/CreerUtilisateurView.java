package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ChoisirUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.CreerUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeProgressControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeProgress;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class CreerUtilisateurView extends Stage {
    private CreerUtilisateurControleur controleur;
    private HBox conteneurPrincipal = new HBox();

    public CreerUtilisateurView(){
        HBox pseudoHbox = new HBox();
        TextField pseudo = new TextField();
        Label pseudoLabel = new Label("Pseudo: ");
        pseudoHbox.getChildren().addAll(pseudoLabel,pseudo);

        Button buttonCreerUtilisateur = new Button("Creer Utilisateur");
        buttonCreerUtilisateur.setOnAction(e -> {
            controleur.creerUtilisateur(pseudo.getText());
            controleur.saveUtilisateur();
            ModeProgressView mpv = new ModeProgressView();
            ModeProgressControleur mpc = new ModeProgressControleur(controleur.getModele(), mpv);
            controleur.getModele().add(mpv);
            this.close();
        });

        conteneurPrincipal.getChildren().addAll(pseudoHbox,buttonCreerUtilisateur);
        this.setScene(new Scene(conteneurPrincipal,300,50));
        this.setTitle("Creer utilisateur");
        this.show();
    }

    public void setControleur(CreerUtilisateurControleur controleur){this.controleur=controleur;}
}
