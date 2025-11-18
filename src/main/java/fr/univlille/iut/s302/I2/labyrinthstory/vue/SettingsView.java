package fr.univlille.iut.s302.I2.labyrinthstory.vue;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.*;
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
    public SettingsView(){
        VBox root = new VBox();
        root.setSpacing(10);
        Settings settings = Settings.getInstance();
        Map<String, KeyCode> keys = settings.getKeys();
        for(Map.Entry<String, KeyCode> entry : keys.entrySet()){
            HBox hBox = new HBox();
            hBox.setSpacing(10);
            Label title  = new Label(entry.getKey() + " : " +  entry.getValue());
            Button button = new Button("Modifier");
            button.setOnAction(e -> {
                button.setText("Appuyez sur la touche");
            });
        }
    }

    public KeyCode getNewEntry(String key, KeyCode old) {
        AtomicReference<KeyCode> finalKey = new AtomicReference<>(old);
        Stage stg = new Stage();
        VBox root = new VBox();
        Label title  = new Label(key + " - Ancienne touche : " + old);
        Label desc = new Label("Appuyez sur la nouvelle touche");
        Button cancel = new Button("Annuler");
        cancel.setOnAction(e -> {
            finalKey.set(old);
            stg.close();
        });
        Button confirm = new Button("Valider");
        confirm.setOnAction(e -> {
            stg.close();
        });
        Scene sc = new Scene(root);
        sc.setOnKeyPressed(e -> {
            finalKey.set(e.getCode());
        });
        return finalKey.get();
    }

}
