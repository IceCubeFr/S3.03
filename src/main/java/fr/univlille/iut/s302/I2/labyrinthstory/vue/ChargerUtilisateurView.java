package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ChargerUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.CreerUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeProgressControleur;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.File;

public class ChargerUtilisateurView extends Stage {
    private ChargerUtilisateurControleur controleur;
    private VBox conteneurPrincipal = new VBox();
    private ComboBox<String> utilisateurComboBox;

    public ChargerUtilisateurView(){
        Button chargerUtilisateur = new Button("Charger Utilisateur");
        ModeLibreView.setButtonStyle(chargerUtilisateur);
        chargerUtilisateur.setDisable(true);
        utilisateurComboBox = new ComboBox<>();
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

        conteneurPrincipal.getChildren().addAll(utilisateurComboBox,chargerUtilisateur);
        this.setScene(new Scene(conteneurPrincipal,300,300));
        this.setTitle("Charger utilisateur");
        this.show();
    }

    public void setControleur(ChargerUtilisateurControleur controleur){this.controleur=controleur;}
}
