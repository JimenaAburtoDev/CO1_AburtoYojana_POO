package vallegrande.edu.pe.valletech.controller;

import vallegrande.edu.pe.valletech.view.*;

public class DashboardController {

    private DashboardView vista;

    public DashboardController(DashboardView vista){

        this.vista = vista;

        vista.btnProductos.addActionListener(
                e -> abrirProductos()
        );

        vista.btnReportes.addActionListener(
                e -> abrirReporte()
        );

        vista.btnCerrarSesion.addActionListener(
                e -> cerrarSesion()
        );
    }

    private void abrirProductos(){

        ProductoView v =
                new ProductoView();

        new ProductoController(v);

        v.setVisible(true);

        vista.dispose();
    }

    private void abrirReporte(){

        new ReporteController().verReporte();
    }

    private void cerrarSesion(){

        LoginView login =
                new LoginView();

        new LoginController(login);

        login.setVisible(true);

        vista.dispose();
    }
}