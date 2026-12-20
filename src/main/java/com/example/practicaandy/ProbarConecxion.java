package com.example.practicaandy;

import com.example.practicaandy.conexiones.conectorMysql;

import java.sql.Connection;
import java.sql.SQLException;

public class ProbarConecxion {
    public static void main(String[] args) {

        try (Connection conexion = conectorMysql.conectar()) {

            System.out.println("Conexion exitosa a MySQL");

            System.out.println(
                    "Motor: " +
                            conexion.getMetaData().getDatabaseProductName()
            );
            System.out.println(
                    "Versión del servidor: " +
                            conexion.getMetaData().getDatabaseProductVersion()
            );
            System.out.println(
                    "Versión del JDBC: " +
                            conexion.getMetaData().getDriverVersion()
            );
        } catch (SQLException e) {

            System.out.println("Error de conexion");
            System.out.println(e.getMessage());
        }
    }
}
