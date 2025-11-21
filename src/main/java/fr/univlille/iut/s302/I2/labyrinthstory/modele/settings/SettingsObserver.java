package fr.univlille.iut.s302.I2.labyrinthstory.modele.settings;

import javafx.scene.input.KeyCode;

import java.util.Map;

public interface SettingsObserver {
    void updateBinds(Map<Bind, KeyCode> binds);
}
