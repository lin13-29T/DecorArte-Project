/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author liz-elena
 */
import Conection.ConnectionManager;
import Class.ContratoClass;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ContratoDao {

    public void crearContrato(LocalDate fecha, String idCliente, String terminos) throws Exception {
        //CrearContrato
        String sql = "SELECT crear_contrato(?, ?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, java.sql.Date.valueOf(fecha));
            ps.setString(2, "empDec"); // fijo
            ps.setString(3, idCliente);

            ps.executeQuery();
        }

        // 2. Actualizar los términos en el último contrato creado
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                 "UPDATE contrato SET terminos = ? WHERE numcontrato = (SELECT max(numcontrato) FROM contrato)"
             )) {
            ps.setString(1, terminos);
            ps.executeUpdate();
        }
    }

    /**
     * Listar todos los contratos
     */
    public List<ContratoClass> listarContratos() throws Exception {
        List<ContratoClass> lista = new ArrayList<>();
        String sql = "SELECT numcontrato, fechacontrato, codigoemp, idcliente, terminos, idevento FROM contrato ORDER BY numcontrato";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ContratoClass contrato = new ContratoClass(
                    rs.getString("numcontrato"),
                    rs.getDate("fechacontrato").toLocalDate(),
                    rs.getString("idcliente"),
                    rs.getString("terminos"),
                    rs.getString("idevento")
                );
                lista.add(contrato);
            }
        }
        return lista;
    }

    /**
     * Buscar contrato por número
     */
    public ContratoClass buscarContratoPorNumero(String numero) throws Exception {
        String sql = "SELECT numcontrato, fechacontrato, codigoemp, idcliente, terminos, idevento FROM contrato WHERE numcontrato = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, numero);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new ContratoClass(
                        rs.getString("numcontrato"),
                        rs.getDate("fechacontrato").toLocalDate(),
                        rs.getString("idcliente"),
                        rs.getString("terminos"),
                        rs.getString("idevento")
                    );
                }
            }
        }
        return null;
    }

    /**
     * Eliminar contrato por número
     */
    public void eliminarContrato(String numero) throws Exception {
        String sql = "DELETE FROM contrato WHERE numcontrato = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, numero);
            ps.executeUpdate();
        }
    }

    /**
     * Modificar términos de un contrato
     */
   public void modificarContrato(String numero, String nuevosTerminos) throws Exception {
    String sql = "UPDATE contrato SET terminos = ? WHERE numcontrato = ?";
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, nuevosTerminos);  // nuevos términos
        ps.setString(2, numero);          // contrato a actualizar

        int filas = ps.executeUpdate();
        if (filas == 0) {
            throw new Exception("No se encontró el contrato con número: " + numero);
        }
    }
}

}
