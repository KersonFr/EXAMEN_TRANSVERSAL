package com.example.examen_transversal.DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/nombreBasedeDatos";
    private static final String NOMBRE = "root";
    private static final String CLAVE = "NOSE XD";

    public static Connection getConexion() throws SQLException{
        return DriverManager.getConnection(URL,NOMBRE,CLAVE);
    }

}
