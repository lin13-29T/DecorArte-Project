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
import Conection.ConnectionManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ServicioProveedorDAO {
    public void insertarServcioProveedor(ServicioProductoClass servicio,String IdProveedor) throws Exception{
        String sql="SELECT Agregar_ServProv(?,?)";
        String codigo=servicio.getCodigo();
     
         try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ps.setString(2, IdProveedor);
            
             ps.executeQuery();
         }catch (SQLException e) {
            if (e.getMessage().contains("duplicate")) {
                throw new Exception("Ya existe un servicio/producto con el código: " + servicio.getCodigo());
            }
            System.out.print(e.getMessage());
            throw new Exception("Error al insertar servicio: " + e.getMessage());
        }
      
    }
    
}
