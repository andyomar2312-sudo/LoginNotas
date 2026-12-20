package com.example.practicaandy.controladores;

import com.example.practicaandy.Navegacion;
import com.example.practicaandy.doa.AsignaturaDAO;
import com.example.practicaandy.modelos.Asignatura;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class AsignaturasController {

    @FXML private TableView<Asignatura> tabla;
    @FXML private TableColumn<Asignatura, Integer> colId;
    @FXML private TableColumn<Asignatura, String> colNombre;
    @FXML private TableColumn<Asignatura, Integer> colCreditos;
    @FXML private Label lblMensaje;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCreditos.setCellValueFactory(new PropertyValueFactory<>("creditos"));

        try {
            tabla.setItems(FXCollections.observableArrayList(
                    new AsignaturaDAO().consultarAsignaturas()));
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