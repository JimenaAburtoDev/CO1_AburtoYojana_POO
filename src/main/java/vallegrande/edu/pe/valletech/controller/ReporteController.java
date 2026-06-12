package vallegrande.edu.pe.valletech.controller;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;
import vallegrande.edu.pe.valletech.model.ConexionBD;

import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;

public class ReporteController {

    public void verReporte() {

        Connection cn = null;

        try {

            cn = ConexionBD.getConexion();

            if (cn == null) {
                System.out.println("❌ Error: no se pudo conectar a la base de datos");
                return;
            }


            InputStream jrxml = getClass().getResourceAsStream("/reportes/producto.jrxml");

            if (jrxml == null) {
                System.out.println("❌ No se encontró el archivo JRXML en /reportes/");
                return;
            }

            System.out.println("✔ JRXML cargado correctamente");


            JasperReport report = JasperCompileManager.compileReport(jrxml);


            HashMap<String, Object> params = new HashMap<>();


            JasperPrint print = JasperFillManager.fillReport(report, params, cn);


            JasperViewer viewer = new JasperViewer(print, false);
            viewer.setTitle("Reporte de Productos");
            viewer.setVisible(true);

            System.out.println("✔ Reporte generado correctamente");

        } catch (Exception e) {
            System.out.println("❌ Error al generar el reporte:");
            e.printStackTrace();

        } finally {
            try {
                if (cn != null && !cn.isClosed()) {
                    cn.close();
                }
            } catch (Exception e) {
                System.out.println("⚠ Error al cerrar conexión");
            }
        }
    }
}