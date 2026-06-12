package vallegrande.edu.pe.valletech.controller;

import vallegrande.edu.pe.valletech.model.UsuarioDAO;
import vallegrande.edu.pe.valletech.view.DashboardView;
import vallegrande.edu.pe.valletech.view.LoginView;
import vallegrande.edu.pe.valletech.view.RegistroView;

import javax.swing.*;

public class LoginController {

    private LoginView vista;
    private UsuarioDAO usuarioDAO;

    public LoginController(LoginView vista) {

        this.vista = vista;
        this.usuarioDAO = new UsuarioDAO();

        vista.btnIngresar.addActionListener(
                e -> login()
        );

        vista.btnRegistrar.addActionListener(
                e -> abrirRegistro()
        );
    }

    private void login() {

        String usuario =
                vista.txtUsuario.getText();

        String password =
                String.valueOf(
                        vista.txtPassword.getPassword()
                );

        boolean acceso =
                usuarioDAO.validarLogin(
                        usuario,
                        password
                );

        if (acceso) {

            JOptionPane.showMessageDialog(
                    vista,
                    "Bienvenido al sistema"
            );

            DashboardView dashboard =
                    new DashboardView();

            new DashboardController(
                    dashboard
            );

            dashboard.setVisible(true);

            vista.dispose();

        } else {

            JOptionPane.showMessageDialog(
                    vista,
                    "Usuario o contraseña incorrectos"
            );
        }
    }

    private void abrirRegistro() {

        RegistroView registro =
                new RegistroView();

        new RegistroController(
                registro
        );

        registro.setVisible(true);
    }
}