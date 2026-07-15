package dao;

import modelo.Almacenes;
import util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la gestión de almacenes.
 */
public class AlmacenesDAO {

    // Insertar almacen
    public boolean insertar(Almacenes Almacenes) {

        String sql = "INSERT INTO bodegas(nombre, ubicacion) VALUES(?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, Almacenes.getNombre());
            ps.setString(2, Almacenes.getUbicacion());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
            return false;

        }

    }

    // Listar almacenes
    public List<Almacenes> listar() {

        List<Almacenes> lista = new ArrayList<>();

        String sql = "SELECT * FROM bodegas";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Almacenes bodega = new Almacenes();
                bodega.setId(rs.getInt("id"));
                bodega.setNombre(rs.getString("nombre"));
                bodega.setUbicacion(rs.getString("ubicacion"));

                lista.add(bodega);

            }

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

        return lista;

    }

    // Actualizar bodega
    public boolean actualizar(Almacenes Almacenes) {

        String sql = "UPDATE bodegas SET nombre=?, ubicacion=? WHERE id=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, Almacenes.getNombre());
            ps.setString(2, Almacenes.getUbicacion());
            ps.setInt(3, Almacenes.getId());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
            return false;

        }

    }

    // Eliminar almacen
    public boolean eliminar(int id) {

        String sql = "DELETE FROM bodegas WHERE id=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

            return false;

        }

    }

}