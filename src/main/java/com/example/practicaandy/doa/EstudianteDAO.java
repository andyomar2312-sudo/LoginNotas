package com.example.practicaandy.doa;

import com.example.practicaandy.Sesion;
import com.example.practicaandy.conexiones.conectorMysql;
import com.example.practicaandy.modelos.Estudiante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EstudianteDAO {

    public ArrayList<Estudiante> consultarEstudiantes() throws SQLException {
        Sesion.exigirProfesor();
        ArrayList<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, carrera, edad, promedio "
                + "FROM estudiantes ORDER BY id";
        try (Connection c = conectorMysql.conectar();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Estudiante(rs.getInt("id"), rs.getString("nombre"),
                        rs.getString("apellido"), rs.getString("carrera"),
                        rs.getInt("edad"), rs.getDouble("promedio")));
            }
        }
        return lista;
    }
}