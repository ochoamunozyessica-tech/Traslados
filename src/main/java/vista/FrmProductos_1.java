package vista;

import dao.ProductoDAO;
import modelo.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Módulo de Interfaz Gráfica para la Gestión de Productos.
 */
public class FrmProductos extends JFrame {

    // --- Componentes de la Interfaz ---
    private JTextField txtNombre;
    private JTextField txtDescripcion;
    private JTextField txtStock;

    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;

    private JTable tblProductos;
    private DefaultTableModel modeloTabla;
    
    private int idProducto = 0;

    // --- Capa de Acceso a Datos ---
    private ProductoDAO productoDAO = new ProductoDAO();

    /**
     * Constructor del Formulario
     */
    public FrmProductos() {
        // Configuración básica de la ventana principal
        setTitle("Gestión de Productos");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false); 

        // Inicialización de componentes gráficos
        iniciarComponentes();
        
        // Carga inicial de datos en la tabla
        cargarProductos();

        setVisible(true);
    }

    /**
     * Inicializa y posiciona todos los elementos visuales en el contenedor
     */
    private void iniciarComponentes() {
        setLayout(null); 

        // --- Etiquetas y Campos de Texto ---
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 30, 100, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(120, 30, 200, 25);
        add(txtNombre);

        // Corrección del orden duplicado previo de Descripción y Stock
        JLabel lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setBounds(30, 70, 100, 25);
        add(lblDescripcion);

        txtDescripcion = new JTextField();
        txtDescripcion.setBounds(120, 70, 200, 25);
        add(txtDescripcion);

        JLabel lblStock = new JLabel("Stock:");
        lblStock.setBounds(30, 110, 100, 25);
        add(lblStock);

        txtStock = new JTextField();
        txtStock.setBounds(120, 110, 100, 25);
        add(txtStock);

        
        // --- Botones de Operación ---
btnGuardar = new JButton("Guardar");
btnGuardar.setBounds(30, 160, 100, 30);
btnGuardar.addActionListener(e -> guardarProducto());
add(btnGuardar);

btnActualizar = new JButton("Actualizar");
btnActualizar.setBounds(150, 160, 110, 30);
add(btnActualizar);

btnEliminar = new JButton("Eliminar"); 
btnEliminar.setBounds(280, 160, 100, 30);
btnEliminar.addActionListener(e -> eliminarProducto()); 
add(btnEliminar);

btnLimpiar = new JButton("Limpiar");
btnLimpiar.setBounds(400, 160, 100, 30);
btnLimpiar.addActionListener(e -> limpiarCampos());
add(btnLimpiar);

        // --- Configuración de Tabla y Desplazamiento ---
        modeloTabla = new DefaultTableModel(); 
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Descripción");
        modeloTabla.addColumn("Stock");

        tblProductos = new JTable(modeloTabla);

        JScrollPane scroll = new JScrollPane(tblProductos);
        scroll.setBounds(30, 220, 620, 200);
        add(scroll);

        // CORRECCIÓN 1: El listener debe asignarse aquí, dentro de iniciarComponentes
        tblProductos.getSelectionModel().addListSelectionListener(e -> {
            // getValueIsAdjusting evita que el evento se dispare dos veces (al hacer click y al soltarlo)
            if (!e.getValueIsAdjusting()) {
                seleccionarProducto();
            }
        });
    }

    /**
     * Captura los datos del formulario, los valida e invoca la inserción en la BD
     */
    private void guardarProducto() 
    {
        try {
            Producto producto = new Producto();
            producto.setNombre(txtNombre.getText().trim());
            producto.setDescripcion(txtDescripcion.getText().trim());
            producto.setStock(Integer.parseInt(txtStock.getText().trim()));

            boolean resultado = productoDAO.insertar(producto);

            if (resultado) {
                JOptionPane.showMessageDialog(this, "Producto registrado correctamente");
                limpiarCampos();
                cargarProductos();
            } else {
                JOptionPane.showMessageDialog(this, "No fue posible registrar el producto");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: El campo 'Stock' debe recibir un valor numérico entero.");
        }
    }
    
private void actualizarProducto() {

    try {

        Producto producto = new Producto();

        producto.setId(idProducto);
        producto.setNombre(txtNombre.getText());
        producto.setDescripcion(txtDescripcion.getText());
        producto.setStock(Integer.parseInt(txtStock.getText()));

        boolean resultado = productoDAO.actualizar(producto);

        if (resultado) {

            JOptionPane.showMessageDialog(this,
                    "Producto actualizado correctamente");

            txtNombre.setText("");
            txtDescripcion.setText("");
            txtStock.setText("");

            idProducto = 0;

            cargarProductos();

        } else {

            JOptionPane.showMessageDialog(this,
                    "No fue posible actualizar el producto");

        }

    } catch (Exception e) {

        JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage());

    }

}
private void eliminarProducto() {

    if (idProducto == 0) {

        JOptionPane.showMessageDialog(this,
                "Seleccione un producto.");

        return;

    }

    int opcion = JOptionPane.showConfirmDialog(
            this,
            "¿Desea eliminar este producto?",
            "Confirmar",
            JOptionPane.YES_NO_OPTION);

    if (opcion == JOptionPane.YES_OPTION) {

        boolean resultado = productoDAO.eliminar(idProducto);

        if (resultado) {

            JOptionPane.showMessageDialog(this,
                    "Producto eliminado correctamente");

            txtNombre.setText("");
            txtDescripcion.setText("");
            txtStock.setText("");

            idProducto = 0;

            cargarProductos();

        } else {

            JOptionPane.showMessageDialog(this,
                    "No fue posible eliminar el producto");

        }

    }

}
  
  private void seleccionarProducto() {
    int fila = tblProductos.getSelectedRow();
    
   
    if (fila >= 0) { 
        try {
            idProducto = Integer.parseInt(modeloTabla.getValueAt(fila, 0).toString());
            if (modeloTabla.getValueAt(fila, 1) != null) {
                txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
            }
            if (modeloTabla.getValueAt(fila, 2) != null) {
                txtDescripcion.setText(modeloTabla.getValueAt(fila, 2).toString());
            }
            if (modeloTabla.getValueAt(fila, 3) != null) {
                txtStock.setText(modeloTabla.getValueAt(fila, 3).toString());
            }
        } catch (Exception e) {
            // Ignoramos el parpadeo visual que ocurre al refrescar filas
            System.out.println("Aviso: Selección omitida durante la actualización.");
        }
    }
}

    /**
     * Consulta los registros vigentes en la base de datos y los renderiza en la tabla
     */
    private void cargarProductos() {
        if (modeloTabla == null) return;
        
        // Limpia las filas existentes para evitar duplicaciones visuales
        modeloTabla.setRowCount(0);

        // Iteración sobre la lista de objetos devuelta por el DAO
        for (Producto p : productoDAO.listar()) {
            modeloTabla.addRow(new Object[]{
                p.getId(),
                p.getNombre(),
                p.getDescripcion(),
                p.getStock()
            });
        }
    }

    /**
     * Restablece los campos de texto del formulario
     */
    private void limpiarCampos() {
        txtNombre.setText("");
        txtDescripcion.setText("");
        txtStock.setText("");
        tblProductos.clearSelection(); // Quita la selección de la tabla al limpiar
    }

    /**
     * Método de entrada principal de la aplicación
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmProductos());
    }
}