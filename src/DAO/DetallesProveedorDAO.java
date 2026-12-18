/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Class.DetallesProveedor;
import Conection.ConnectionManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author luisa
 */

public class DetallesProveedorDAO {

    public List<DetallesProveedor> obtenerDetallesProveedor(String idProveedor) throws Exception {
        List<DetallesProveedor> lista = new ArrayList<>();

        String sql = "SELECT * FROM detalles_provedor(?) AS t("
                   + "idproveedor varchar, "
                   + "proveedor varchar, "
                   + "direccion varchar, "
                   + "telefono varchar, "
                   + "email varchar, "
                   + "tipo_servicio varchar, "
                   + "codigo_servicio varchar, "
                   + "producto varchar, "
                   + "descripcion varchar, "
                   + "categoria varchar, "
                   + "preciounitario numeric)";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, idProveedor);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DetallesProveedor detalle = new DetallesProveedor(
                        rs.getString("idproveedor"),
                        rs.getString("proveedor"),
                        rs.getString("direccion"),
                        rs.getString("telefono"),
                        rs.getString("email"),
                        rs.getString("tipo_servicio"),
                        rs.getString("codigo_servicio"),
                        rs.getString("producto"),
                        rs.getString("descripcion"),
                        rs.getString("categoria"),
                        rs.getDouble("preciounitario")
                    );
                    lista.add(detalle);
                }
            }
        } catch (SQLException e) {
            throw new Exception("Error al obtener detalles del proveedor: " + e.getMessage(), e);
        }
        return lista;
    }
}




