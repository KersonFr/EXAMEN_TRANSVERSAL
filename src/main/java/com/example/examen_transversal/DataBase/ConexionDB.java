package com.example.examen_transversal.DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/examen_transversal";
    private static final String NOMBRE = "root";
    private static final String CLAVE = "";

    public static Connection conectar() throws SQLException{
        return DriverManager.getConnection(URL,NOMBRE,CLAVE);
    }

}
