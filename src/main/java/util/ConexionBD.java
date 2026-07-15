package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase para conectar con la base de datos MySQL.
 * Proyecto: Sistema de Traslados de Inventario
 */
public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/inventario_db";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "Admin123.";

    public static Connection getConnection() {

        Connection conexion = null;

        try {

            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);

            System.out.println("✅ Conexión exitosa.");

        } catch (SQLException e) {

            System.out.println("❌ Error al conectar.");
            e.printStackTrace();

        }

        return conexion;

    }

}

