package vallegrande.edu.pe.valletech.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public boolean registrar(Producto p){

        String sql =
                "INSERT INTO producto(nombre,categoria,precio,stock) VALUES(?,?,?,?)";

        try{

            Connection cn = ConexionBD.getConexion();

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setString(1,p.getNombre());
            ps.setString(2,p.getCategoria());
            ps.setDouble(3,p.getPrecio());
            ps.setInt(4,p.getStock());

            return ps.executeUpdate() > 0;

        }catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }

    public List<Producto> listar(){

        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM producto";

        try{

            Connection cn = ConexionBD.getConexion();

            Statement st = cn.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){

                Producto p = new Producto();

                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setCategoria(rs.getString("categoria"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));

                lista.add(p);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return lista;
    }

    public boolean actualizar(Producto p){

        String sql =
                "UPDATE producto SET nombre=?,categoria=?,precio=?,stock=? WHERE id=?";

        try{

            Connection cn = ConexionBD.getConexion();

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setString(1,p.getNombre());
            ps.setString(2,p.getCategoria());
            ps.setDouble(3,p.getPrecio());
            ps.setInt(4,p.getStock());
            ps.setInt(5,p.getId());

            return ps.executeUpdate() > 0;

        }catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }

    public boolean eliminar(int id){

        String sql =
                "DELETE FROM producto WHERE id=?";

        try{

            Connection cn = ConexionBD.getConexion();

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setInt(1,id);

            return ps.executeUpdate() > 0;

        }catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }

    public List<Producto> buscar(String nombre){

        List<Producto> lista = new ArrayList<>();

        String sql =
                "SELECT * FROM producto WHERE nombre LIKE ?";

        try{

            Connection cn = ConexionBD.getConexion();

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setString(1,"%"+nombre+"%");

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()){

                Producto p = new Producto();

                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setCategoria(rs.getString("categoria"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));

                lista.add(p);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return lista;
    }
}