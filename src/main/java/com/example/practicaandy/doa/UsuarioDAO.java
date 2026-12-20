package com.example.practicaandy.doa;

import com.example.practicaandy.modelos.Usuario;
import com.example.practicaandy.conexiones.conectorMysql;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public Usuario autenticar(String usuario, String password) throws SQLException {
        String sql = """
                SELECT u.id, u.usuario, u.perfil, u.estudiante_id,
                       e.nombre, e.apellido
                FROM usuarios u
                LEFT JOIN estudiantes e ON e.id = u.estudiante_id
                WHERE u.usuario = ? AND u.contrasena = SHA2(?, 256)
                """;
        try (Connection c = conectorMysql.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                String nombre = rs.getString("nombre") == null
                        ? rs.getString("usuario")
                        : rs.getString("nombre") + " " + rs.getString("apellido");
                return new Usuario(rs.getInt("id"), rs.getString("usuario"),
                        rs.getString("perfil"), rs.getInt("estudiante_id"), nombre);
            }
        }
    }
}
