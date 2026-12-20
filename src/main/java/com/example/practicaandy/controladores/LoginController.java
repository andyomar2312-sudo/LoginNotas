package com.example.practicaandy.controladores;



import com.example.practicaandy.Navegacion;
import com.example.practicaandy.Sesion;
import com.example.practicaandy.doa.UsuarioDAO;
import com.example.practicaandy.modelos.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import java.sql.SQLException;


public class LoginController {

    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private Label lblMensaje;

    private UsuarioDAO dao = new UsuarioDAO();

    @FXML
    private void ingresar() {
        String usuario = txtUsuario.getText().trim();
        String password = txtPassword.getText();

        if (usuario.isEmpty() || password.isEmpty()) {
            lblMensaje.setText("Ingrese usuario y contraseña");
            return;
        }
        try {
            Usuario u = dao.autenticar(usuario, password);
            if (u == null) {
                lblMensaje.setText("Usuario o contraseña incorrectos");
                return;
            }
            Sesion.iniciar(u);
            if (Sesion.esProfesor()) {
                Navegacion.ir(txtUsuario, "profesor-menu-view.fxml", "Menú del profesor");
            } else {
                Navegacion.ir(txtUsuario, "estudiante-menu-view.fxml", "Menú del estudiante");
            }
        } catch (SQLException e) {
            lblMensaje.setText("Error de conexión con MySQL");
        }
    }

    @FXML
    private void limpiar() {
        txtUsuario.clear();
        txtPassword.clear();
        lblMensaje.setText("");
    }
}
