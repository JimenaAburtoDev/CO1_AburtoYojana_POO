package vallegrande.edu.pe.valletech;

import vallegrande.edu.pe.valletech.controller.LoginController;
import vallegrande.edu.pe.valletech.view.LoginView;

public class main {

    public static void main(String[] args) {

        LoginView vista =
                new LoginView();

        new LoginController(vista);

        vista.setVisible(true);
    }
}