package modelo;

/**
 * Modelo de la entidad Bodega
 * Proyecto: Sistema de Traslados de Inventario
 */
public class Almacenes {

    private int id;
    private String nombre;
    private String ubicacion;

    // Constructor vacío
    public Almacenes() {
    }

    // Constructor con parámetros
    public Almacenes(int id, String nombre, String ubicacion) {
        this.id = id;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public String toString() {
        return nombre;
    }
}