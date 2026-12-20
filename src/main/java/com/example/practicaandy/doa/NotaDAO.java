package com.example.practicaandy.doa;

import com.example.practicaandy.Sesion;
import com.example.practicaandy.modelos.Nota;
import com.example.practicaandy.conexiones.conectorMysql;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class NotaDAO {

    public ArrayList<Nota> consultarTodas() throws SQLException {
        Sesion.exigirProfesor();
        String sql = """
                SELECT e.nombre, e.apellido, a.nombre AS asignatura, n.calificacion
                FROM notas n
                JOIN estudiantes e ON e.id = n.estudiante_id
                JOIN asignaturas a ON a.id = n.asignatura_id
                ORDER BY e.apellido, e.nombre, a.nombre
                """;
        return ejecutar(sql, 0);
    }

    public ArrayList<Nota> consultarPorEstudiante() throws SQLException {
        Sesion.exigirEstudiante();
        String sql = """
                SELECT e.nombre, e.apellido, a.nombre AS asignatura, n.calificacion
                FROM notas n
                JOIN estudiantes e ON e.id = n.estudiante_id
                JOIN asignaturas a ON a.id = n.asignatura_id
                WHERE n.estudiante_id = ?
                ORDER BY a.nombre
                """;
        return ejecutar(sql, Sesion.getUsuario().getEstudianteId());
    }

    private ArrayList<Nota> ejecutar(String sql, int estudianteId) throws SQLException {
        ArrayList<Nota> lista = new ArrayList<>();
        try (Connection c = conectorMysql.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            if (estudianteId != 0) {
                ps.setInt(1, estudianteId);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Nota(
                            rs.getString("nombre") + " " + rs.getString("apellido"),
                            rs.getString("asignatura"),
                            rs.getDouble("calificacion")));
                }
            }
        }
        return lista;
    }

    public boolean registrar(int estudianteId, int asignaturaId, double calificacion)
            throws SQLException {
        Sesion.exigirProfesor();
        int profesorId = Sesion.getUsuario().getId();

        try (Connection c = conectorMysql.conectar()) {
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT id FROM usuarios WHERE id = ? AND perfil = 'PROFESOR'")) {
                ps.setInt(1, profesorId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        throw new SecurityException("El usuario no es PROFESOR");
                    }
                }
            }
            String sql = "INSERT INTO notas "
                    + "(estudiante_id, asignatura_id, profesor_id, calificacion) "
                    + "VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setInt(1, estudianteId);
                ps.setInt(2, asignaturaId);
                ps.setInt(3, profesorId);
                ps.setDouble(4, calificacion);
                return ps.executeUpdate() == 1;
            }
        }
    }
}