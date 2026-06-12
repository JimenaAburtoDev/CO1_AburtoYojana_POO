package vallegrande.edu.pe.valletech.view;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    public JTextField txtUsuario;
    public JPasswordField txtPassword;

    public JButton btnIngresar;
    public JButton btnRegistrar;

    public LoginView() {

        setTitle("ValleTech Login");
        setSize(450,280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Color azul = new Color(173,216,230);

        JPanel panel = new JPanel(new GridLayout(4,2,10,10));
        panel.setBackground(azul);

        txtUsuario = new JTextField();
        txtPassword = new JPasswordField();

        btnIngresar = new JButton("Ingresar");
        btnRegistrar = new JButton("Registrarse");

        panel.add(new JLabel("Usuario"));
        panel.add(txtUsuario);

        panel.add(new JLabel("Contraseña"));
        panel.add(txtPassword);

        panel.add(btnIngresar);
        panel.add(btnRegistrar);

        add(panel);
    }
}