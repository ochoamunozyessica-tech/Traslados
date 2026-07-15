package vista;

import java.sql.Connection;
import util.ConexionBD;

public class PruebaConexion {

    public static void main(String[] args) {

        Connection conexion = ConexionBD.getConnection();

        if (conexion != null) {
            System.out.println("================================");
            System.out.println("CONEXIÓN EXITOSA");
            System.out.println("================================");
        } else {
            System.out.println("No fue posible conectar.");
        }

    }

}