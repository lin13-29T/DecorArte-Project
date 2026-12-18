/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import Class.ProveedorCLase;
import Conection.ConnectionManager;
import Class.DetallesProveedor;
/**
 *
 * @author luisa
 */
public class ProveedorDao {

    // Insertar proveedor usando función SQL
   public void insertarProveedor(ProveedorCLase proveedor) {
    String sql = "SELECT crear_proveedor(?, ?, ?, ?, ?, ?,?)";
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, proveedor.getNombre());
        ps.setString(2, proveedor.getDireccion());
        ps.setString(3, proveedor.getTelefono());
        ps.setString(4, proveedor.getEmail());
        ps.setString(5, proveedor.getTipoServicio());
        ps.setString(6, proveedor.getResponsable());
        ps.setString(7, proveedor.getEstado());
        
        ps.execute();
    } catch (Exception e) {
        e.printStackTrace();
    }
}



    // Consultar todos los proveedores
    public List<ProveedorCLase> listarProveedores() {
        List<ProveedorCLase> lista = new ArrayList<>();
        String sql = "SELECT idproveedor, nombre, direccion, tiposervicio, telefono, email, nombreresponsable,estado FROM proveedor ORDER BY idproveedor";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ProveedorCLase p = new ProveedorCLase(
                    rs.getString("idproveedor"),
                    rs.getString("nombre"),
                    rs.getString("direccion"),
                    rs.getString("tiposervicio"),
                    rs.getString("telefono"),
                    rs.getString("email"),
                    rs.getString("nombreresponsable"),
                    rs.getString("estado")    
                );
                lista.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    
    
    // --- Nuevos metodos aylinnnn --- //

public ProveedorCLase buscarProveedorPorId(String id) {
    String sql = "SELECT idproveedor, nombre, direccion, tiposervicio, telefono, email, nombreresponsable,estado FROM proveedor WHERE idproveedor = ?";
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, id);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return new ProveedorCLase(
                    rs.getString("idproveedor"),
                    rs.getString("nombre"),
                    rs.getString("direccion"),
                    rs.getString("tiposervicio"),
                    rs.getString("telefono"),
                    rs.getString("email"),
                    rs.getString("nombreresponsable"),
                    rs.getString("estado")
                );
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
}

public void eliminarProvedor(String id) {
    String sql = "SELECT eliminar_proveedor(?)";
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, id);
         ps.executeQuery(); 
        
    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void actualizarProveedor(ProveedorCLase p) {
    String sql = "SELECT modificar_proveedor(?, ?, ?, ?, ?, ?, ?,?)";
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)){

        ps.setString(1, p.getIdProveedor());   // ID fijo
        ps.setString(2, p.getNombre());
        ps.setString(3, p.getDireccion());
         ps.setString(5, p.getTelefono());
        ps.setString(6, p.getEmail());
        ps.setString(4, p.getTipoServicio());
        ps.setString(7, p.getResponsable());
         ps.setString(8, p.getEstado());

        ps.executeQuery();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
  
public List<DetallesProveedor> obtenerDetallesProveedor(String idProveedor) throws Exception  {
    List<DetallesProveedor> lista = new ArrayList<>();
    String sql = "SELECT detalles_provedor(?)";
    
    try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                DetallesProveedor p = new DetallesProveedor(
                    rs.getString("idproveedor"),
                    rs.getString("proveedor"),
                    rs.getString("direccion"),
                    rs.getString("telefono"),
                    rs.getString("email"),
                    rs.getString("tiposervicio"),
                    rs.getString("codgioServicio") ,
                    rs.getString("producto") ,
                    rs.getString("descripcion") ,
                    rs.getString("categoria"),
                    rs.getDouble("precioUnitario") 
                        
                );
                lista.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    return lista;
}

}