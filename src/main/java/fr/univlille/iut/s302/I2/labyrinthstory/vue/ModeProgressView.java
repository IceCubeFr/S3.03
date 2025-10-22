package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeLibreControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeProgressControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeProgress;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;

public class ModeProgressView extends Stage implements ModeProgressObserver{
    private ModeProgressControleur controleur;
    private HBox conteneurPrincipal = new HBox();
    private Label pseudoLabel;

    public ModeProgressView(){
        pseudoLabel = new Label("pseudo");

        conteneurPrincipal.getChildren().addAll(pseudoLabel);
        this.setScene(new Scene(conteneurPrincipal,300,300));
        this.setTitle("Mode Progress");
        this.show();
    }

    public void setControleur(ModeProgressControleur controleur){this.controleur=controleur;}

    public void update(ModeProgress mp){
        pseudoLabel.setText(mp.getPseudo());
    };
}

