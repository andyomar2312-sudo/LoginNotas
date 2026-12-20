package com.example.practicaandy.controladores;

import com.example.practicaandy.Navegacion;
import com.example.practicaandy.Sesion;
import com.example.practicaandy.modelos.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MenuProfesorController {

    @FXML private Label lblNombre;
    @FXML private Label lblPerfil;

    @FXML
    public void initialize() {
        Usuario u = Sesion.getUsuario();
        lblNombre.setText("Usuario: " + u.getNombreCompleto());
        lblPerfil.setText("Perfil: " + u.getPerfil());
    }

    @FXML
    private void abrirEstudiantes() {
        Navegacion.ir(lblNombre, "estudiantes-view.fxml", "Estudiantes");
    }

    @FXML
    private void abrirAsignaturas() {
        Navegacion.ir(lblNombre, "asignaturas-view.fxml", "Asignaturas");
    }

    @FXML
    private void abrirRegistrarNota() {
        Navegacion.ir(lblNombre, "registrar-nota-view.fxml", "Registrar calificación");
    }

    @FXML
    private void abrirNotas() {
        Navegacion.ir(lblNombre, "notas-view.fxml", "Calificaciones");
    }

    @FXML
    private void cerrarSesion() {
        Sesion.cerrar();
        Navegacion.ir(lblNombre, "login-view.fxml", "Inicio de sesión");
    }
}
