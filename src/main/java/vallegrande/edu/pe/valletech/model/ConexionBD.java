package vallegrande.edu.pe.valletech.model;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3308/valletech";

    private static final String USER =
            "jimena";

    private static final String PASSWORD =
            "12345";

    public static Connection getConexion() {

        Connection cn = null;

        try {

            Class.forName(
                    "com.mysql.cj.jdbc.Driver"
            );

            cn = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println(
                    "Conexión exitosa"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        return cn;
    }
}