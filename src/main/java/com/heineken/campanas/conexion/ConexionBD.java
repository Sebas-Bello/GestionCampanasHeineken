package com.heineken.campanas.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
        "jdbc:mysql://localhost:3306/gestion_campanas";

    public static Connection conectar() throws SQLException {

        String usuario = System.getenv("DB_USER");
        String contrasena = System.getenv("DB_PASSWORD");

        if (usuario == null || contrasena == null) {
            throw new SQLException(
                "Debes configurar DB_USER y DB_PASSWORD."
            );
        }

        return DriverManager.getConnection(
            URL,
            usuario,
            contrasena
        );
    }
}