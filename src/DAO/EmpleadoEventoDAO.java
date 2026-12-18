/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author luisa
 */
package DAO;

import Class.EmpleadoEvento;
import Conection.ConnectionManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoEventoDAO {

    public void insertar(EmpleadoEvento ee) throws Exception {
        String sql = "SELECT crear_responsabilidad(?, ?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
             ps.setString(1, ee.getIdEvento());
            ps.setString(2, ee.getIdEmpleado());
            ps.setString(3, ee.getResponsabilidad());
           
             ps.executeQuery();
        }catch (SQLException e) {
        if (e.getMessage().contains("duplicate")) {
            throw new Exception("Ya empleado ya esta asignado a al evento: " + ee.getIdEmpleado());
        }
        System.out.print(e.getMessage());
        throw new Exception("Error al insertar cliente: " + e.getMessage());
    }
    }

    public void eliminar(String idEvento, String idEmpleado) throws SQLException {
        String sql = "DELETE FROM empleadEvento WHERE idEvento = ? AND idEmpleado = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idEvento);
            ps.setString(2, idEmpleado);
            ps.executeUpdate();
        } 
    }

    public List<EmpleadoEvento> consultarPorEvento(String idEvento) throws SQLException {
        List<EmpleadoEvento> lista = new ArrayList<>();
        String sql = "SELECT * FROM empleadEvento WHERE idEvento = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idEvento);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                EmpleadoEvento ee = new EmpleadoEvento(
                    rs.getString("idEvento"),
                    rs.getString("idEmpleado"),
                    rs.getString("Responsabilidad")
                );
                lista.add(ee);
            }
        }
        return lista;
    }

    public List<EmpleadoEvento> consultarPorEmpleado(String idEmpleado) throws SQLException {
        List<EmpleadoEvento> lista = new ArrayList<>();
        String sql = "SELECT * FROM empleadEvento WHERE idEmpleado = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idEmpleado);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                EmpleadoEvento ee = new EmpleadoEvento(
                    rs.getString("idEvento"),
                    rs.getString("idEmpleado"),
                    rs.getString("Responsabilidad")
                );
                lista.add(ee);
            }
        }
        return lista;
    }
}

