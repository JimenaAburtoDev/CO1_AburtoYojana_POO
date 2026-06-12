package vallegrande.edu.pe.valletech.view;

import javax.swing.*;
import java.awt.*;

public class DashboardView extends JFrame {

    public JButton btnProductos;
    public JButton btnReportes;
    public JButton btnCerrarSesion;

    public DashboardView() {

        setTitle("Dashboard");
        setSize(450,350);
        setLocationRelativeTo(null);

        Color azul = new Color(173,216,230);

        JPanel panel =
                new JPanel(
                        new GridLayout(3,1,15,15)
                );

        panel.setBackground(azul);

        btnProductos =
                new JButton("Gestión de Productos");

        btnReportes =
                new JButton("Reportes");

        btnCerrarSesion =
                new JButton("Cerrar Sesión");

        panel.add(btnProductos);
        panel.add(btnReportes);
        panel.add(btnCerrarSesion);

        add(panel);
    }
}