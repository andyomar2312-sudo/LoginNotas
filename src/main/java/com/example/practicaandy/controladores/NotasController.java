package com.example.practicaandy.controladores;

import com.example.practicaandy.Navegacion;
import com.example.practicaandy.Sesion;
import com.example.practicaandy.doa.NotaDAO;
import com.example.practicaandy.modelos.Nota;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.ArrayList;

public class NotasController {

    @FXML private Label lblTitulo;
    @FXML private TableView<Nota> tabla;
    @FXML private TableColumn<Nota, String> colEstudiante;
    @FXML private TableColumn<Nota, String> colAsignatura;
    @FXML private TableColumn<Nota, Double> colCalificacion;
    @FXML private Label lblMensaje;

    private NotaDAO dao = new NotaDAO();

    @FXML
    public void initialize() {
        colEstudiante.setCellValueFactory(new PropertyValueFactory<>("estudiante"));
        colAsignatura.setCellValueFactory(new PropertyValueFactory<>("asignatura"));
        colCalificacion.setCellValueFactory(new PropertyValueFactory<>("calificacion"));

        try {
            ArrayList<Nota> lista;
            if (Sesion.esProfesor()) {
                lblTitulo.setText("Todas las calificaciones");
                lista = dao.consultarTodas();
            } else {
                lblTitulo.setText("Mis calificaciones");
                tabla.getColumns().remove(colEstudiante);
                lista = dao.consultarPorEstudiante();
            }
            tabla.setItems(FXCollections.observableArrayList(lista));
        } catch (SQLException e) {
            lblMensaje.setText("Error de conexión con MySQL");
        } catch (SecurityException e) {
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void volver() {
        if (Sesion.esProfesor()) {
            Navegacion.ir(tabla, "profesor-menu-view.fxml", "Menú del profesor");
        } else {
            Navegacion.ir(tabla, "estudiante-menu-view.fxml", "Menú del estudiante");
        }
    }
}
