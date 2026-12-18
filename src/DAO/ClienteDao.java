/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Class.ClienteClass;
import Conection.ConnectionManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la gestión de clientes
 * @author liz-elena
 */
public class ClienteDao {

    // Insertar cliente
    public void insertarCliente(ClienteClass cliente) throws Exception {
    String sql = "SELECT crear_cliente(?,?,?,?,?,?,?,?)";
    
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, cliente.getNumDocumento());
        ps.setString(2, cliente.getNombre());
        ps.setString(3, cliente.getApellido());
        ps.setString(4, cliente.getDireccion());
        ps.setString(5, cliente.getTelefono());
        ps.setString(6, cliente.getEmail());
        ps.setBoolean(7, cliente.getTratoPreferencial());
        
        if (cliente.getTratoPreferencial()) {
                ps.setString(8, cliente.getTarifa());
            } else {
                ps.setNull(8, java.sql.Types.VARCHAR);
            }
        
        ps.executeQuery();
    } catch (SQLException e) {
        if (e.getMessage().contains("duplicate")) {
            throw new Exception("Ya existe un cliente con el documento: " + cliente.getNumDocumento());
        }
        throw new Exception("Error al insertar cliente: " + e.getMessage());
    }
}


    // Listar todos los clientes
    public List<ClienteClass> listarClientes() throws Exception {
        List<ClienteClass> lista = new ArrayList<>();
        String sql = "SELECT numdocumento, nombre, apellido, direccion, telefono, email, tratopreferencial FROM cliente ORDER BY nombre";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                ClienteClass cliente = new ClienteClass(
                    rs.getString("numdocumento"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("direccion"),
                    rs.getString("telefono"),
                    rs.getString("email"),
                    rs.getBoolean("tratopreferencial"),
                    null    
                );
                lista.add(cliente);
            }
        } catch (SQLException e) {
            throw new Exception("Error al listar clientes: " + e.getMessage());
        }
        return lista;
    }

    // Buscar cliente por documento
    public ClienteClass buscarClientePorDocumento(String documento) throws Exception {
        String sql = "SELECT numdocumento, nombre, apellido, direccion, telefono, email, tratopreferencial FROM cliente WHERE numdocumento = ?";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, documento);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new ClienteClass(
                        rs.getString("numdocumento"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("direccion"),
                        rs.getString("telefono"),
                        rs.getString("email"),
                        rs.getBoolean("tratopreferencial"),
                        null    
                    );
                }
            }
        } catch (SQLException e) {
            throw new Exception("Error al buscar cliente: " + e.getMessage());
        }
        return null;
    }

    // Actualizar cliente
    public void actualizarCliente(ClienteClass cliente) throws Exception {
    String sql = "SELECT modificar_cliente(?,?,?,?,?,?,?,?)";
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, cliente.getNumDocumento());
        ps.setString(2, cliente.getNombre());
        ps.setString(3, cliente.getApellido());
        ps.setString(4, cliente.getDireccion());
        ps.setString(5, cliente.getTelefono());
        ps.setString(6, cliente.getEmail());
        ps.setBoolean(7, cliente.getTratoPreferencial());

        // ⚡ Nuevo parámetro: tarifa
        if (cliente.getTratoPreferencial() && cliente.getTarifa() != null) {
            ps.setString(8, cliente.getTarifa());
        } else {
            ps.setNull(8, java.sql.Types.VARCHAR); // si no tiene tarifa → NULL
        }

        ps.executeQuery();

    } catch (SQLException e) {
        throw new Exception("Error al actualizar cliente: " + e.getMessage());
    }
}


    // Eliminar cliente
    public void eliminarCliente(String documento) throws Exception {
        String sql = "SELECT eliminar_cliente(?)";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, documento);
             ps.executeQuery(); 
        } catch (SQLException e) {
            throw new Exception("Error al eliminar cliente: " + e.getMessage());
        }
    }

    // Verificar si existe un cliente por documento
    public boolean existeCliente(String documento) throws Exception {
        String sql = "SELECT COUNT(*) FROM cliente WHERE numdocumento = ?";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, documento);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            throw new Exception("Error al verificar cliente: " + e.getMessage());
        }
        return false;
    }
}