/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author luisa
 */
import Class.ServicioProductoClass;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import Class.ProveedorCLase;
import Conection.ConnectionManager;
import java.sql.SQLException;
import java.math.BigDecimal;


public class ServicioProductoDAO {
    
    public void insertarServicio(ServicioProductoClass servicio) throws Exception {
        String sql = "SELECT crear_servicioproducto(?,?,?,?,?,?)";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, servicio.getNombre());
            ps.setString(2, servicio.getDescripcion());
            ps.setString(3,servicio.getCategoria());
            ps.setBigDecimal(4,BigDecimal.valueOf(servicio.getPrecio()));
            ps.setBoolean(5, servicio.isEsTercero());
           
            if (servicio.isEsTercero()) {
                ps.setString(6, servicio.getIdProveedor());
            } else {
                ps.setNull(6, java.sql.Types.VARCHAR);
            }
            
            ps.executeQuery();
        } catch (SQLException e) {
            if (e.getMessage().contains("duplicate")) {
                throw new Exception("Ya existe un servicio/producto con el código: " + servicio.getCodigo());
            }
            throw new Exception("Error al insertar servicio: " + e.getMessage());
        }
      ;
       
    }
    
    
    
    public List<ServicioProductoClass> listarServicios() throws Exception {
        List<ServicioProductoClass> lista = new ArrayList<>();
        String sql = "SELECT codigo, nombre, descripcion,categoria, preciounitario, estercero,idproveedor FROM servicioproducto ORDER BY codigo ";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                ServicioProductoClass servicio = new ServicioProductoClass(
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getString("categoria"),
                    rs.getDouble("preciounitario"),
                    rs.getBoolean("estercero"),
                    rs.getString("idproveedor")
                );
                lista.add(servicio);
            }
        }
        return lista;
    }
    
    public ServicioProductoClass buscarServicioPorCodigo(String codigo) throws Exception {
        String sql = "SELECT codigo, codigoempresa,nombre, descripcion, categoria ,preciounitario, estercero,idproveedor FROM servicioproducto WHERE codigo = ?";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, codigo);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new ServicioProductoClass(
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getString("categoria"),
                        rs.getDouble("preciounitario"),
                        rs.getBoolean("estercero"),
                         rs.getString("idproveedor")
                    );
                }
            }
        }
        return null;
    }
    
     public void actualizarServicio(ServicioProductoClass servicio) throws Exception {
    String sql = "SELECT actualizar_servicioproducto(?,?,?,?,?,?,?)"; 

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

      
        ps.setString(1, servicio.getCodigo());               
        ps.setString(2, servicio.getNombre());          
        ps.setBigDecimal(3, BigDecimal.valueOf(servicio.getPrecio()));
        ps.setString(4, servicio.getDescripcion());          
        ps.setString(5, servicio.getCategoria());            
        ps.setBoolean(6, servicio.isEsTercero());           

     
        if (servicio.isEsTercero() && servicio.getIdProveedor() != null) {
            ps.setString(7, servicio.getIdProveedor());      
        } else {
            ps.setNull(7, java.sql.Types.VARCHAR);           
        }

        ps.executeQuery();

    } catch (SQLException e) {
        throw new Exception("Error al actualizar servicio: " + e.getMessage());
    }
}


    public void eliminarServicio(String codigo) throws Exception {
        String sql = "SELECT eliminar_servproduc(?)";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, codigo);
            ps.executeQuery(); 
       
        } catch (SQLException e) {
        throw new Exception("Error al eliminar servicio: " + e.getMessage());
    }
    }
    
}
