package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeLibreControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeProgressControleur;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;

public class ModeProgressView extends Stage{
    private ModeProgressControleur controleur;
    private HBox conteneurPrincipal = new HBox();

    public ModeProgressView(){


        this.setScene(new Scene(conteneurPrincipal,300,300));
        this.setTitle("Mode Progress");
        this.show();
    }

    public void setControleur(ModeProgressControleur controleur){this.controleur=controleur;}
}

