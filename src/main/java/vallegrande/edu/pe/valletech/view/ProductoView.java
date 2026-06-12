package vallegrande.edu.pe.valletech.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProductoView extends JFrame {

    public JTextField txtId;
    public JTextField txtNombre;
    public JTextField txtCategoria;
    public JTextField txtPrecio;
    public JTextField txtStock;
    public JTextField txtBuscar;

    public JButton btnRegistrar;
    public JButton btnActualizar;
    public JButton btnEliminar;
    public JButton btnBuscar;
    public JButton btnSalir;

    public JTable tabla;
    public DefaultTableModel modelo;

    public ProductoView() {

        setTitle("Gestión de Productos");
        setSize(900,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel datos = new JPanel(new GridLayout(6,2,5,5));

        txtId = new JTextField();
        txtId.setEditable(false);

        txtNombre = new JTextField();
        txtCategoria = new JTextField();
        txtPrecio = new JTextField();
        txtStock = new JTextField();
        txtBuscar = new JTextField();

        datos.add(new JLabel("ID"));
        datos.add(txtId);

        datos.add(new JLabel("Nombre"));
        datos.add(txtNombre);

        datos.add(new JLabel("Categoría"));
        datos.add(txtCategoria);

        datos.add(new JLabel("Precio"));
        datos.add(txtPrecio);

        datos.add(new JLabel("Stock"));
        datos.add(txtStock);

        datos.add(new JLabel("Buscar"));
        datos.add(txtBuscar);

        JPanel botones = new JPanel();

        btnRegistrar = new JButton("Registrar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnBuscar = new JButton("Buscar");
        btnSalir = new JButton("Salir");

        botones.add(btnRegistrar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnBuscar);
        botones.add(btnSalir);

        modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("NOMBRE");
        modelo.addColumn("CATEGORIA");
        modelo.addColumn("PRECIO");
        modelo.addColumn("STOCK");

        tabla = new JTable(modelo);

        add(datos, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
    }
}