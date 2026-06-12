package vallegrande.edu.pe.valletech.controller;

import vallegrande.edu.pe.valletech.model.Producto;
import vallegrande.edu.pe.valletech.model.ProductoDAO;
import vallegrande.edu.pe.valletech.view.DashboardView;
import vallegrande.edu.pe.valletech.view.ProductoView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ProductoController {

    private ProductoView vista;
    private ProductoDAO dao;

    public ProductoController(
            ProductoView vista
    ) {

        this.vista = vista;
        this.dao = new ProductoDAO();

        listar();

        vista.btnRegistrar.addActionListener(
                e -> registrar()
        );

        vista.btnActualizar.addActionListener(
                e -> actualizar()
        );

        vista.btnEliminar.addActionListener(
                e -> eliminar()
        );

        vista.btnBuscar.addActionListener(
                e -> buscar()
        );

        vista.btnSalir.addActionListener(
                e -> salir()
        );

        vista.tabla.getSelectionModel().addListSelectionListener(
                e -> cargarDatosTabla()
        );
    }

    private void registrar() {

        try {

            Producto p = new Producto();

            p.setNombre(
                    vista.txtNombre.getText()
            );

            p.setCategoria(
                    vista.txtCategoria.getText()
            );

            p.setPrecio(
                    Double.parseDouble(
                            vista.txtPrecio.getText()
                    )
            );

            p.setStock(
                    Integer.parseInt(
                            vista.txtStock.getText()
                    )
            );

            if (dao.registrar(p)) {

                JOptionPane.showMessageDialog(
                        vista,
                        "Producto registrado"
                );

                limpiar();

                listar();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    vista,
                    "Datos inválidos"
            );
        }
    }

    private void actualizar() {

        try {

            Producto p = new Producto();

            p.setId(
                    Integer.parseInt(
                            vista.txtId.getText()
                    )
            );

            p.setNombre(
                    vista.txtNombre.getText()
            );

            p.setCategoria(
                    vista.txtCategoria.getText()
            );

            p.setPrecio(
                    Double.parseDouble(
                            vista.txtPrecio.getText()
                    )
            );

            p.setStock(
                    Integer.parseInt(
                            vista.txtStock.getText()
                    )
            );

            if (dao.actualizar(p)) {

                JOptionPane.showMessageDialog(
                        vista,
                        "Producto actualizado"
                );

                listar();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    vista,
                    "Error al actualizar"
            );
        }
    }

    private void eliminar() {

        try {

            int id =
                    Integer.parseInt(
                            vista.txtId.getText()
                    );

            if (dao.eliminar(id)) {

                JOptionPane.showMessageDialog(
                        vista,
                        "Producto eliminado"
                );

                limpiar();

                listar();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    vista,
                    "Seleccione un producto"
            );
        }
    }

    private void buscar() {

        String texto =
                vista.txtBuscar.getText();

        DefaultTableModel modelo =
                (DefaultTableModel)
                        vista.tabla.getModel();

        modelo.setRowCount(0);

        List<Producto> lista =
                dao.buscar(texto);

        for (Producto p : lista) {

            modelo.addRow(
                    new Object[]{
                            p.getId(),
                            p.getNombre(),
                            p.getCategoria(),
                            p.getPrecio(),
                            p.getStock()
                    }
            );
        }
    }

    private void listar() {

        DefaultTableModel modelo =
                (DefaultTableModel)
                        vista.tabla.getModel();

        modelo.setRowCount(0);

        List<Producto> lista =
                dao.listar();

        for (Producto p : lista) {

            modelo.addRow(
                    new Object[]{
                            p.getId(),
                            p.getNombre(),
                            p.getCategoria(),
                            p.getPrecio(),
                            p.getStock()
                    }
            );
        }
    }

    private void cargarDatosTabla() {

        int fila =
                vista.tabla.getSelectedRow();

        if (fila >= 0) {

            vista.txtId.setText(
                    vista.tabla.getValueAt(fila, 0).toString()
            );

            vista.txtNombre.setText(
                    vista.tabla.getValueAt(fila, 1).toString()
            );

            vista.txtCategoria.setText(
                    vista.tabla.getValueAt(fila, 2).toString()
            );

            vista.txtPrecio.setText(
                    vista.tabla.getValueAt(fila, 3).toString()
            );

            vista.txtStock.setText(
                    vista.tabla.getValueAt(fila, 4).toString()
            );
        }
    }

    private void limpiar() {

        vista.txtId.setText("");
        vista.txtNombre.setText("");
        vista.txtCategoria.setText("");
        vista.txtPrecio.setText("");
        vista.txtStock.setText("");
        vista.txtBuscar.setText("");
    }

    private void salir() {

        DashboardView dashboard =
                new DashboardView();

        new DashboardController(
                dashboard
        );

        dashboard.setVisible(true);

        vista.dispose();
    }
}