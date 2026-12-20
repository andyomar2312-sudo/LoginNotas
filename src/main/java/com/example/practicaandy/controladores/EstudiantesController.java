package com.example.practicaandy.controladores;

import com.example.practicaandy.Navegacion;
import com.example.practicaandy.doa.EstudianteDAO;
import com.example.practicaandy.modelos.Estudiante;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class EstudiantesController {

    @FXML private TableView<Estudiante> tabla;
    @FXML private TableColumn<Estudiante, Integer> colId;
    @FXML private TableColumn<Estudiante, String> colNombre;
    @FXML private TableColumn<Estudiante, String> colApellido;
    @FXML private TableColumn<Estudiante, String> colCarrera;
    @FXML private TableColumn<Estudiante, Integer> colEdad;
    @FXML private TableColumn<Estudiante, Double> colPromedio;
    @FXML private Label lblMensaje;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        colCarrera.setCellValueFactory(new PropertyValueFactory<>("carrera"));
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));
        colPromedio.setCellValueFactory(new PropertyValueFactory<>("promedio"));

        try {
            tabla.setItems(FXCollections.observableArrayList(
                    new EstudianteDAO().consultarEstudiantes()));
        } catch (SQLException e) {
            lblMensaje.setText("Error de conexión con MySQL");
        } catch (SecurityException e) {
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void volver() {
        Navegacion.ir(tabla, "profesor-menu-view.fxml", "Menú del profesor");
    }
}