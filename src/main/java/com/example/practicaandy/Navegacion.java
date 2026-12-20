package com.example.practicaandy;

import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.Node;

import java.io.IOException;


public class Navegacion {

    public static void ir(Node nodo, String fxml, String titulo) {
        Stage ventana = (Stage) nodo.getScene().getWindow();
        ir(ventana, fxml, titulo);
    }

    public static void ir(Stage ventana, String fxml, String titulo) {
        if (!tienePermiso(fxml)) {
            Sesion.cerrar();
            fxml = "login-view.fxml";
            titulo = "Inicio de sesión";
        }
        try {
            FXMLLoader loader = new FXMLLoader(Navegacion.class.getResource(fxml));
            ventana.setScene(new Scene(loader.load(), 700, 500));
            ventana.setTitle(titulo);
            ventana.centerOnScreen();
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR,
                    "No se pudo abrir la pantalla " + fxml + ": " + e.getMessage()).show();
        }
    }

    private static boolean tienePermiso(String fxml) {
        return switch (fxml) {
            case "login-view.fxml" -> true;
            case "estudiante-menu-view.fxml" -> Sesion.esEstudiante();
            case "notas-view.fxml" -> Sesion.getUsuario() != null;
            default -> Sesion.esProfesor();
        };
    }
}
