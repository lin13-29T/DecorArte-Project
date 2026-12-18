/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author luisa
 */

import java.util.AbstractCollection;
import Class.ContratoServicio;
import DAO.ContratoServicioDAO;
import Class.DetallesServiciosCOntratados;
import Class.ContratoServicio;
import Class.EmpleadoEvento;
import Conection.ConnectionManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
        
public class ContratoServicioDAO {
   public void insertarServcioContratado(ContratoServicio servicio) throws Exception{
        String sql="SELECT agregar_ServicioContratado(?,?,?,?,?)";
      
         try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, servicio.getCodigoServicio());
            ps.setString(2, servicio.getNumContrato());
            ps.setInt(3, servicio.getCantidad());
            ps.setInt(4, servicio.getPrecio());
            ps.setString(5, servicio.getCondicioneso());
            
             ps.executeQuery();
         }catch (SQLException e) {
            if (e.getMessage().contains("duplicate")) {
                throw new Exception("Ya esta contratado el servicio con el código: " + servicio.getCodigoServicio());
            }
        
            throw new Exception("Error al insertar servicio: " + e.getMessage());
        }
      
    }
   
   public List< DetallesServiciosCOntratados> cargarServiciosContratados(String idContrato) throws SQLException {
        List<DetallesServiciosCOntratados> list =new ArrayList();
         String sql = "SELECT * FROM detalles_servicios(?) AS t(" +
                 "codigo varchar, " +
                 "nombre varchar, " +
                 "cantidad int, " +
                 "precio int, " +
                 "condiciones varchar)";
         
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, idContrato);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
               DetallesServiciosCOntratados cont = new DetallesServiciosCOntratados(
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getInt("precio"),
                    rs.getInt("cantidad"),
                    rs.getString("condiciones")
                );
                list.add(cont);
            }
        }
        return list;
   }
      
 public List<String> obtenerListaServicios() throws SQLException {
    List<String> servicios = new ArrayList<>();
    String sql = "SELECT nombre, codigo FROM servicioproducto ORDER BY nombre";

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            String item = rs.getString("nombre") + " - " + rs.getString("codigo");
            servicios.add(item);
        }
    }
    return servicios;
}


    
}
