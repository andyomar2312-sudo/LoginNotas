package com.example.practicaandy.controladores;

import com.example.practicaandy.Navegacion;
import com.example.practicaandy.Sesion;
import com.example.practicaandy.modelos.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MenuEstuduanteController {

    @FXML
    private Label lblNombre;
    @FXML private Label lblPerfil;

    @FXML
    public void initialize() {
        Usuario u = Sesion.getUsuario();
        lblNombre.setText("Usuario: " + u.getNombreCompleto());
        lblPerfil.setText("Perfil: " + u.getPerfil());
    }

    @FXML
    private void consultarCalificaciones() {

        Navegacion.ir(lblNombre, "notas-view.fxml", "Mis calificaciones");
    }

    @FXML
    private void cerrarSesion() {
        Sesion.cerrar();
        Navegacion.ir(lblNombre, "login-view.fxml", "Inicio de sesión");
    }
}