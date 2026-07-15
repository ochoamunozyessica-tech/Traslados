package vista;

import javax.swing.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {

        setTitle("Menú Principal");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lbl = new JLabel("SISTEMA DE INVENTARIO");
        lbl.setBounds(120, 50, 200, 30);
        add(lbl);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}