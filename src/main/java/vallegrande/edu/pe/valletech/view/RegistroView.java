package vallegrande.edu.pe.valletech.view;

import javax.swing.*;
import java.awt.*;

public class RegistroView extends JFrame {

    public JTextField txtUsuario;
    public JPasswordField txtPassword;
    public JButton btnRegistrar;

    public RegistroView() {

        setTitle("Registro de Usuario");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3,2,10,10));

        panel.add(new JLabel("Usuario"));
        txtUsuario = new JTextField();
        panel.add(txtUsuario);

        panel.add(new JLabel("Password"));
        txtPassword = new JPasswordField();
        panel.add(txtPassword);

        btnRegistrar = new JButton("Registrar");
        panel.add(new JLabel());
        panel.add(btnRegistrar);

        add(panel);
    }
}