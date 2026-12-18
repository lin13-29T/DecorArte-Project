/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Conection.ConnectionManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import Class.ModificacionesContrato;
import Class.PagoClass;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;
        

/**
 *
 * @author luisa
 */
public class PagoDAO {
    public void pagar(PagoClass pago, String numcontrato) throws Exception {
    String sql = "INSERT INTO pago(numcontrato, fecha, montopago, estado) VALUES (?, ?, ?, ?)";
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, numcontrato);
        ps.setDate(2, java.sql.Date.valueOf(pago.getFecha()));
        ps.setInt(3, pago.getMonto());
        ps.setString(4, pago.getEstado());

        ps.executeUpdate();
    } catch (SQLException e) {
        throw new Exception("❌ Error al registrar pago: " + e.getMessage());
    }
}

  
    public List<PagoClass> cargarPagos(String numContrato) throws SQLException{
        List<PagoClass> list=new ArrayList();
        String sql="SELECT * FROM pago WHERE numcontrato = ?";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1,  numContrato);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                PagoClass pago = new PagoClass(
                    rs.getDate("fecha").toLocalDate(),
                    rs.getInt("montopago"),
                    rs.getString("estado")
                   
                );
                list.add(pago);
            }
        }
         return list;
    }
    
}

