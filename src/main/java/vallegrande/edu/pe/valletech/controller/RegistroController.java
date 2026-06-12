package vallegrande.edu.pe.valletech.controller;

import vallegrande.edu.pe.valletech.model.Usuario;
import vallegrande.edu.pe.valletech.model.UsuarioDAO;
import vallegrande.edu.pe.valletech.view.LoginView;
import vallegrande.edu.pe.valletech.view.RegistroView;

import javax.swing.*;

public class RegistroController {

    private RegistroView vista;
    private UsuarioDAO dao;

    public RegistroController(RegistroView vista) {
        this.vista = vista;
        this.dao = new UsuarioDAO();

        this.vista.btnRegistrar.addActionListener(e -> registrar());
    }

    private void registrar() {

        String user = vista.txtUsuario.getText();
        String pass = String.valueOf(vista.txtPassword.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Complete todos los campos");
            return;
        }

        Usuario u = new Usuario(user, pass);

        boolean ok = dao.registrarUsuario(u);

        if (ok) {

            JOptionPane.showMessageDialog(vista, "Usuario registrado correctamente");


            LoginView login = new LoginView();
            new LoginController(login);
            login.setVisible(true);

            vista.dispose();

        } else {

            JOptionPane.showMessageDialog(vista, "Error al registrar usuario");
        }
    }
}