package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.*;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

public class SettingsView extends Stage {
    private final Settings settings = Settings.getInstance();

    public SettingsView(){
        VBox root = new VBox();
        root.setSpacing(10);
        Map<Bind, KeyCode> keys = settings.getKeys();
        for(Map.Entry<Bind, KeyCode> entry : keys.entrySet()){
            HBox hBox = new HBox();
            hBox.setSpacing(10);
            Label title  = new Label(entry.getKey() + " : " +  entry.getValue());
            Button button = new Button("Modifier");
            button.setOnAction(e -> {
                setNewEntry(entry.getKey(), entry.getValue());
            });
            hBox.getChildren().addAll(title,button);
            root.getChildren().add(hBox);
        }
        root.setAlignment(Pos.CENTER);
        Scene sc =  new Scene(root, 400, 200);
        this.setScene(sc);
        this.show();
    }

    public void setNewEntry(Bind key, KeyCode old) {
        KeyCode newKey = null;
        Stage stg = new Stage();
        VBox root = new VBox();
        Label title  = new Label(key + " - Ancienne touche : " + old);
        Label desc = new Label("Appuyez sur la nouvelle touche");
        HBox buttons = new HBox();
        Button cancel = new Button("Annuler");
        cancel.setOnAction(e -> {
            settings.setBind(key, old);
            stg.close();
        });
        Button confirm = new Button("Valider");
        confirm.setDisable(true);
        buttons.getChildren().addAll(cancel, confirm);
        buttons.setSpacing(10);
        root.getChildren().addAll(title,desc,buttons);
        root.setSpacing(10);
        Scene sc = new Scene(root, 500, 200);
        sc.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                stg.close();
            }
            desc.setText("Nouvelle touche : " + e.getCode());
            confirm.setDisable(false);
            confirm.setOnAction(ev -> {
                settings.setBind(key, e.getCode());
                stg.close();
            });
        });
        stg.setScene(sc);
        stg.show();
    }

}
