package vista;

import dao.ProductoDAO;
import modelo.Producto;

public class PruebaProducto {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();

        Producto p = new Producto(0, "Atun", "Atun Aceite", 50);

        if (dao.insertar(p)) {
            System.out.println("Producto insertado correctamente");
        } else {
            System.out.println("Error al insertar producto");
        }

    }
}