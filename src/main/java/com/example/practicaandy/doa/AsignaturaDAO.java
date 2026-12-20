package com.example.practicaandy.doa;

import com.example.practicaandy.Sesion;
import com.example.practicaandy.conexiones.conectorMysql;
import com.example.practicaandy.modelos.Asignatura;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AsignaturaDAO {

    public ArrayList<Asignatura> consultarAsignaturas() throws SQLException {
        Sesion.exigirProfesor();
        ArrayList<Asignatura> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, creditos FROM asignaturas ORDER BY id";
        try (Connection c = conectorMysql.conectar();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Asignatura(rs.getInt("id"),
                        rs.getString("nombre"), rs.getInt("creditos")));
            }
        }
        return lista;
    }
}
