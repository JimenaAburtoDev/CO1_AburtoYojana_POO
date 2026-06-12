package vallegrande.edu.pe.valletech.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UsuarioDAO {


    public boolean registrarUsuario(Usuario u) {

        String sql = "INSERT INTO usuario(usuario, password) VALUES(?, ?)";

        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, u.getUsuario());
            ps.setString(2, u.getPassword());

            int filas = ps.executeUpdate();

            return filas > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // VALIDAR LOGIN
    public boolean validarLogin(String usuario, String password) {

        String sql = "SELECT * FROM usuario WHERE usuario=? AND password=?";

        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, password);

            return ps.executeQuery().next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}