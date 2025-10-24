package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ChargerUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.CreerUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeProgressControleur;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.File;

public class ChargerUtilisateurView extends Stage {
    private ChargerUtilisateurControleur controleur;
    private BorderPane conteneurPrincipal = new BorderPane();
    private ComboBox<String> utilisateurComboBox;

    public ChargerUtilisateurView(){
        HBox header = MenuView.getHeader(this);
        conteneurPrincipal.setTop(header);
        VBox content = new VBox();
        content.setSpacing(20);
        content.setPadding(new Insets(20));
        content.setAlignment(Pos.CENTER);
        Button chargerUtilisateur = new Button("Charger Utilisateur");
        ModeLibreView.setButtonStyle(chargerUtilisateur);
        ModeLibreView.setButtonStyle(chargerUtilisateur);
        chargerUtilisateur.setPadding(new Insets(20));
        chargerUtilisateur.setDisable(true);
        utilisateurComboBox = new ComboBox<>();
        ModeLibreView.setButtonStyle(utilisateurComboBox);
        utilisateurComboBox.setPromptText("Choisissez un utilisateur");
        utilisateurComboBox.setOnAction(e -> {
            chargerUtilisateur.setDisable(utilisateurComboBox.getValue() == null);
        });

        File dossierUtilisateur = new File("data/utilisateur");
        String[] fichiers = dossierUtilisateur.list();
        for(int i=0;i<fichiers.length;i++){
            utilisateurComboBox.getItems().add(fichiers[i].replace(".laby",""));
        }

        chargerUtilisateur.setOnAction(e -> {
            controleur.chargerUtilisateur(utilisateurComboBox.getValue());
            ModeProgressView mpv = new ModeProgressView();
            ModeProgressControleur mpc = new ModeProgressControleur(controleur.getModele(), mpv);
            controleur.getModele().add(mpv);
            this.close();
        });

        content.getChildren().addAll(utilisateurComboBox,chargerUtilisateur);
        conteneurPrincipal.setCenter(content);
        this.setScene(new Scene(conteneurPrincipal,300,300));
        this.setResizable(false);
        this.setTitle("Charger utilisateur");
        this.show();
    }

    public void setControleur(ChargerUtilisateurControleur controleur){this.controleur=controleur;}
}
