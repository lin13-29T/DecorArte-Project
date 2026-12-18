/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author luisa
 */
import Conection.ConnectionManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import Class.ModificacionesContrato;
import java.sql.SQLException;

public class ModificacionContratoDAO {
    public void insertarModificaciones(ModificacionesContrato contrato) throws Exception{
        String sql="SELECT registrar_modificacion(?,?)";

      try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
       

           ps.setString(1,contrato.getNumContrato());
           ps.setString(2,contrato.getModificaciones());
        
               ps.executeQuery();
      }catch (SQLException e) {
          System.out.print(e.getMessage());
            throw new Exception("Error insertar el proveedor: " + e.getMessage(), e);    
    }  
  }
    
    public List<ModificacionesContrato> cargarModificaciones(String idContrato)throws SQLException{
         List<ModificacionesContrato> list=new ArrayList();
         String sql = "SELECT * FROM modificaciones WHERE numContrato = ?";
         
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, idContrato);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                ModificacionesContrato m = new ModificacionesContrato(
                    rs.getString("NumContrato"),
                    rs.getString("detalles"),
                    rs.getDate("fechas").toLocalDate()
                );
                list.add(m);
            }
        }
         return list;
    }
}