package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.LabyrintheControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeLibreControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeLibre;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ModeLibreView extends Stage {
    protected ModeLibreControleur controleur;
    protected HBox conteneurPrincipal = new HBox();;

    public ModeLibreView() {
        Button buttonCreerLaby = new Button("Creer labyrinthe");
        Spinner<Integer> spinnerLenght = new Spinner<>(10,200,10);
        Spinner<Integer> spinnerWidth = new Spinner<>(10,200,10);
        Slider sliderPourcentage = new Slider(0.0,1.0,0.5);

        buttonCreerLaby.setOnAction(e -> {
            controleur.creerLabyrinth(spinnerLenght.getValue(),spinnerWidth.getValue(),sliderPourcentage.getValue());
            this.close();
        });
        conteneurPrincipal.getChildren().addAll(spinnerLenght,spinnerWidth,sliderPourcentage,buttonCreerLaby);
        this.setScene(new Scene(conteneurPrincipal,600,100));
        this.setTitle("Mode Libre");
        this.show();
    }

    public void setControleur(ModeLibreControleur controleur){this.controleur=controleur;}
}
