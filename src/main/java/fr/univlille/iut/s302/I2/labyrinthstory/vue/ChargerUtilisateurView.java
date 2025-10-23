package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ChargerUtilisateurControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.CreerUtilisateurControleur;
import javafx.scene.Scene;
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
        utilisateurComboBox = new ComboBox<>();
        File dossierUtilisateur = new File("data/utilisateur");
        String[] fichiers = dossierUtilisateur.list();
        for(int i=0;i<fichiers.length;i++){
            utilisateurComboBox.getItems().add(fichiers[i]);
        }
        conteneurPrincipal.getChildren().addAll(utilisateurComboBox);
        this.setScene(new Scene(conteneurPrincipal,300,300));
        this.setTitle("Charger utilisateur");
        this.show();
    }

    public void setControleur(ChargerUtilisateurControleur controleur){this.controleur=controleur;}
}
