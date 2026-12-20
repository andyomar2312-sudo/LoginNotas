package com.example.practicaandy.controladores;


import com.example.practicaandy.Navegacion;
import com.example.practicaandy.doa.AsignaturaDAO;
import com.example.practicaandy.doa.EstudianteDAO;
import com.example.practicaandy.doa.NotaDAO;
import com.example.practicaandy.modelos.Asignatura;
import com.example.practicaandy.modelos.Estudiante;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

public class RegistrarNotaController {

    @FXML private ComboBox<Estudiante> cmbEstudiante;
    @FXML private ComboBox<Asignatura> cmbAsignatura;
    @FXML private TextField txtCalificacion;
    @FXML private Label lblMensaje;

    private NotaDAO notaDAO = new NotaDAO();

    @FXML
    public void initialize() {
        try {
            cmbEstudiante.setItems(FXCollections.observableArrayList(
                    new EstudianteDAO().consultarEstudiantes()));
            cmbAsignatura.setItems(FXCollections.observableArrayList(
                    new AsignaturaDAO().consultarAsignaturas()));
        } catch (SQLException e) {
            lblMensaje.setText("Error de conexión con MySQL");
        } catch (SecurityException e) {
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void registrar() {
        Estudiante estudiante = cmbEstudiante.getValue();
        Asignatura asignatura = cmbAsignatura.getValue();

        if (estudiante == null) {
            lblMensaje.setText("Seleccione un estudiante");
            return;
        }
        if (asignatura == null) {
            lblMensaje.setText("Seleccione una asignatura");
            return;
        }

        double nota;
        try {
            nota = Double.parseDouble(txtCalificacion.getText().trim());
        } catch (NumberFormatException e) {
            lblMensaje.setText("La calificación debe ser un número (use punto decimal)");
            return;
        }
        if (!Double.isFinite(nota) || nota < 0 || nota > 10) {
            lblMensaje.setText("La calificación debe estar entre 0 y 10");
            return;
        }

        try {
            if (notaDAO.registrar(estudiante.getId(), asignatura.getId(), nota)) {
                lblMensaje.setText("Calificación registrada correctamente");
                limpiarCampos();
            } else {
                lblMensaje.setText("No se pudo registrar la calificación");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            lblMensaje.setText("Ya existe una nota para ese estudiante y asignatura");
        } catch (SQLException e) {
            lblMensaje.setText("Error de conexión con MySQL");
        } catch (SecurityException e) {
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void limpiar() {
        limpiarCampos();
        lblMensaje.setText("");
    }

    private void limpiarCampos() {
        cmbEstudiante.setValue(null);
        cmbAsignatura.setValue(null);
        txtCalificacion.clear();
    }

    @FXML
    private void volver() {
        Navegacion.ir(txtCalificacion, "profesor-menu-view.fxml", "Menú del profesor");
    }
}
