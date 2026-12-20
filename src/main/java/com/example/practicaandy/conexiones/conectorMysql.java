package com.example.practicaandy.conexiones;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectorMysql {
    private static final String url = "jdbc:mysql://localhost:3307/instituto1";
    private static final String  usuario ="root";
    private static final String password ="";


    public static Connection conectar() throws SQLException{
        return DriverManager.getConnection(url,usuario,password);
    }


}
