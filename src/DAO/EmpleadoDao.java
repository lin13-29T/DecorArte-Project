/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 
package DAO;

*
 *
 * @author liz-elena
 
public class EmpleadoDao {
    
}
*/
package DAO;

import Class.EmpleadoClass;
import Conection.ConnectionManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Class.EmpleadoEvento;

public class EmpleadoDao {
 
    public void insertarEmpleado(EmpleadoClass empleado) throws Exception {
        String sql = "SELECT insertar_empleado (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, "empDec");   
            ps.setString(2, empleado.getNumDocumento());
            ps.setString(3, empleado.getNombre());
            ps.setString(4, empleado.getApellido());
              ps.setString(5, empleado.getDireccion());
            ps.setString(6, empleado.getTelefono());
            ps.setString(7, empleado.getCargo());
            ps.setString(8, empleado.getDepartamento());
            ps.setString(9, empleado.getEmail());
            
            ps.executeQuery();
        } catch (SQLException e) {
            if (e.getMessage().contains("duplicate")) {
                throw new Exception("Ya existe un empleado con el documento: " + empleado.getNumDocumento());
            }
            throw new Exception("Error al insertar empleado: " + e.getMessage());
        }
    }

    public List<EmpleadoClass> listarEmpleados() throws Exception {
        List<EmpleadoClass> lista = new ArrayList<>();
        String sql = "SELECT codigo,ci, nombre, apellido, idcargo, iddepa, direccion, telefono, email FROM empleado ORDER BY nombre";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                EmpleadoClass empleado = new EmpleadoClass(
                    rs.getString("codigo"),
                    rs.getString("ci"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("idcargo"),
                    rs.getString("iddepa"),
                    rs.getString("direccion"),
                    rs.getString("telefono"),
                    rs.getString("email")
                );
                lista.add(empleado);
            }
        }
        return lista;
    }

    public EmpleadoClass buscarEmpleadoPorDocumento(String documento) throws Exception {
        String sql = "SELECT ci,codigo, nombre, apellido, idcargo, iddepa, direccion, telefono, email FROM empleado WHERE ci = ?";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, documento);
           
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new EmpleadoClass(
                        rs.getString("codigo"),
                        rs.getString("ci"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("idcargo"),
                        rs.getString("iddepa"),
                        rs.getString("direccion"),
                        rs.getString("telefono"),
                        rs.getString("email")
                    );
                }
            }
        }
        return null;
    }

    public void actualizarEmpleado(EmpleadoClass empleado) throws Exception {
        String sql = "SELECT modificar_empleado(?,?,?,?,?,?,?,?)";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
           ps.setString(1, empleado.getNumDocumento());
           ps.setString(2, empleado.getNombre());
           ps.setString(3, empleado.getApellido());
           ps.setString(4, empleado.getDireccion());
           ps.setString(5, empleado.getTelefono());
           ps.setString(6, empleado.getCargo());        // idcargo
           ps.setString(7, empleado.getDepartamento()); // iddepa
           ps.setString(8, empleado.getEmail());

             ps.executeQuery(); 
        }
    }

    public void eliminarEmpleado(String documento) throws Exception {
        String sql = "SELECT eliminar_empleado(?)";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, documento);
              ps.executeQuery(); 
                } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<EmpleadoEvento> obtenerResponsabilidadEmpleado(String idEmpleado) throws Exception {
    List<EmpleadoEvento> lista = new ArrayList<>();
  
    String sql = "SELECT * FROM detalles_empleado(?) AS t(" +
    "idevento varchar, idempleado varchar, responsabilidad varchar, nombre_evento varchar)";

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, idEmpleado);
      
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                EmpleadoEvento emp = new EmpleadoEvento(
                    rs.getString("idevento"),
                    rs.getString("idempleado"),
                    rs.getString("responsabilidad")
                );
                lista.add(emp);
            }
        }
    } catch (SQLException e) {
        throw new Exception("Error al obtener responsabilidades: " + e.getMessage(), e);
    }
 
    return lista;
}

    
   
}
