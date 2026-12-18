/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author luisa
 */
import java.util.List;
import java.util.ArrayList;
import Class.DetallesEventoClass;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import Conection.ConnectionManager;
import java.sql.SQLException;

public class DetallesEventoDAO {
    public List<DetallesEventoClass> cargarDetallesEvento(String idEvento)throws Exception {
        List<DetallesEventoClass> lista = new ArrayList<>();
         String sql = "SELECT * FROM  consultar_evento_detalles(?::text) AS t(" +
                     "codigo varchar, " +
                     "nombre varchar, " +
                     "cantidad int, " +
                     "precioNegociado int, " +
                     "condiciones varchar, " +
                     "proveedor varchar,"+
                     "proveedorNombre varchar)";
         
       try (Connection conn = ConnectionManager.getConnection();
     PreparedStatement ps = conn.prepareStatement(sql)) {
System.out.print(idEvento);
    // primero asignas el parámetro
    ps.setString(1, idEvento);

    // luego ejecutas la consulta
    try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            DetallesEventoClass d = new DetallesEventoClass(
                rs.getString("codigo"),       
                rs.getString("nombre"),
                rs.getInt("cantidad"),
                rs.getInt("precioNegociado"),
                rs.getString("condiciones"),
                rs.getString("proveedor"),
                rs.getString("proveedorNombre")
            );
            lista.add(d);
        }
    }
} catch (SQLException e) {
            System.out.print(e.getMessage());
            throw new Exception("Error al obtener detalles del proveedor: " + e.getMessage(), e);
        }


            
        
        return lista;
    }
      
}
