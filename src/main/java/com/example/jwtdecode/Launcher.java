package com.example.jwtdecode;

import javafx.application.Application;

/**
 * Lanceur dédié pour éviter l'erreur "JavaFX runtime components are missing"
 * dans certains IDE lorsqu'on exécute directement une classe qui étend Application.
 *
 * Exécutez cette classe (et non Main) depuis l'IDE.
 */
public class Launcher {
    public static void main(String[] args) {
        Application.launch(Main.class, args);
    }
}
