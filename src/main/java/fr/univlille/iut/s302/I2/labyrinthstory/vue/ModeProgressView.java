package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeLibreControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.controleur.ModeProgressControleur;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.Etape;
import fr.univlille.iut.s302.I2.labyrinthstory.modele.ModeProgress;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;

public class ModeProgressView extends Stage implements ModeProgressObserver{
    private ModeProgressControleur controleur;
    private VBox conteneurPrincipal = new VBox();
    private Label pseudoLabel;
    private HBox etapesHbox;
    private VBox challengeVbox;
    private int etapeSelected = 1;

    public ModeProgressView(){
        pseudoLabel = new Label("pseudo");
        etapesHbox = new HBox();
        challengeVbox = new VBox();
        HBox facileHbox = new HBox();
        Button buttonFacile = new Button("Facile");
        buttonFacile.setOnAction(e ->{

        });
        HBox moyenHbox = new HBox();
        Button buttonMoyen = new Button("Moyen");
        buttonMoyen.setOnAction(e ->{

        });
        HBox difficileHbox = new HBox();
        Button buttonDifficile = new Button("Difficile");
        buttonDifficile.setOnAction(e ->{

        });
        challengeVbox.getChildren().addAll(facileHbox,moyenHbox,difficileHbox);

        conteneurPrincipal.getChildren().addAll(pseudoLabel, etapesHbox,challengeVbox);
        this.setScene(new Scene(conteneurPrincipal,300,300));
        this.setTitle("Mode Progress");
        this.show();
    }

    public void setControleur(ModeProgressControleur controleur){this.controleur=controleur;}

    public void update(ModeProgress mp){
        pseudoLabel.setText(mp.getPseudo());
        for(Etape etape: mp.getEtapes()){
            Button b = new Button("Etape " + etape.getNumEtape());
            if(etape.getNumEtape() > mp.getEtapeMax()){
                b.setDisable(true);
            }
            b.setOnAction(e ->{
                etapeSelected = etape.getNumEtape();
            });
            etapesHbox.getChildren().add(b);
        }

    };
}

