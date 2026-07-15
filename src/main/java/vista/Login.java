package vista;

import dao.UsuarioDAO;
import javax.swing.*;

public class Login extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public Login() {

        setTitle("Login Sistema Inventario");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lbl1 = new JLabel("Usuario:");
        lbl1.setBounds(20, 20, 100, 25);
        add(lbl1);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(120, 20, 120, 25);
        add(txtUsuario);

        JLabel lbl2 = new JLabel("Password:");
        lbl2.setBounds(20, 60, 100, 25);
        add(lbl2);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(120, 60, 120, 25);
        add(txtPassword);

        btnLogin = new JButton("Ingresar");
        btnLogin.setBounds(90, 110, 100, 30);
        add(btnLogin);

        btnLogin.addActionListener(e -> login());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void login() {

        String user = txtUsuario.getText();
        String pass = new String(txtPassword.getPassword());

        UsuarioDAO dao = new UsuarioDAO();

        if (dao.validarUsuario(user, pass)) {

            JOptionPane.showMessageDialog(this, "Bienvenido al sistema");

            new MenuPrincipal();
            this.dispose();

        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}