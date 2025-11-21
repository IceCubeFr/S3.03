package fr.univlille.iut.s302.I2.labyrinthstory.vue.utilisateurManager;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.utilisateurManager.ChargerUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.gamemodes.modeProgress.ModeProgressControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.MenuView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeLibre.ModeLibreView;
import fr.univlille.iut.s302.I2.labyrinthstory.vue.gamemodes.modeProgress.ModeProgressView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

import java.io.File;

public class ChargerUtilisateurView extends BorderPane {
    private ChargerUtilisateurControleur controleur;
    private ComboBox<String> utilisateurComboBox;
    private Font font;

    public ChargerUtilisateurView(){
        font = new Font(20);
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
        utilisateurComboBox.setPrefWidth(300);

        chargerUtilisateur.setOnAction(e -> {
            controleur.chargerUtilisateur(utilisateurComboBox.getValue());
            ModeProgressView mpv = new ModeProgressView();
            ModeProgressControleur mpc = new ModeProgressControleur(controleur.getModele(), mpv);
            controleur.getModele().add(mpv);
        });
        chargerUtilisateur.setFont(font);
        chargerUtilisateur.setPrefWidth(300);
        chargerUtilisateur.setPrefHeight(50);

        content.getChildren().addAll(utilisateurComboBox,chargerUtilisateur);
        this.setCenter(content);
        MenuView.INSTANCE.conteneurPrincipal.setCenter(this);
    }

    public void setControleur(ChargerUtilisateurControleur controleur){this.controleur=controleur;}
}
