package com.example.practicaandy;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage)  {
       Navegacion.ir(stage ,"login-view.fxml", "Inicio de sesion");
       stage.show();
    }
}
