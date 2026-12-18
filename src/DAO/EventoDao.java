package DAO;

/**
 *
 * @author liz-elena
 */

import Class.EventoClass;
import Conection.ConnectionManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalTime;
import java.time.LocalDate;


public class EventoDao {

    public void insertarEvento(EventoClass evento) throws Exception {
        String sql = "SELECT crear_evento(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, evento.getCodigoEmp());
            ps.setString(2, evento.getNombre());
            ps.setString(3, evento.getTipoEventi());
            ps.setDate(4, java.sql.Date.valueOf(evento.getFechaInicio()));
            ps.setDate(5, java.sql.Date.valueOf(evento.getFechaFin()));
            ps.setTime(6, java.sql.Time.valueOf(evento.getHoraInicio()));
            ps.setTime(7, java.sql.Time.valueOf(evento.getHoraFin()));
            ps.setString(8, evento.getUbicacion());
            ps.setInt(9, evento.getCantidadInvitados());
            ps.setString(10, evento.getConcepto());
            ps.setString(11, evento.getIdCliente());

            ps.executeQuery();
        } catch (SQLException e) {
            if (e.getMessage().contains("duplicate")) {
                throw new Exception("Ya existe un evento con el ID: " + evento.getIdEvento());
            }
            throw new Exception("Error al insertar evento: " + e.getMessage());
        }
    }

    public List<EventoClass> listarEventos() throws Exception {
        List<EventoClass> lista = new ArrayList<>();
        String sql = "SELECT  idevento,codigo,idcliente, nombre, tipo, fechainicio, fechafin, ubicacion, numinvitados,conceptos,idcontrato,horainicio,horafin FROM evento ORDER BY idevento";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                EventoClass evento = new EventoClass(
                    rs.getString("idevento"),
                    rs.getString("codigo"),    
                    rs.getString("idcliente"),
                    rs.getString("nombre"),
                    rs.getString("tipo"),
                    rs.getString("conceptos"),
                    rs.getDate("fechainicio").toLocalDate(),
                    rs.getDate("fechafin").toLocalDate(),
                    rs.getTime("horainicio").toLocalTime(),
                    rs.getTime("horafin").toLocalTime(),
                    rs.getString("ubicacion"),
                    rs.getInt("numinvitados"),
                    rs.getString("idcontrato")
                );
                lista.add(evento);
            }
        }
        return lista;
    }

    public EventoClass buscarEventoPorId(String idEvento) throws Exception {
        String sql = "SELECT idevento,codigo, idcliente, nombre, tipo, conceptos, fechainicio, fechafin, horainicio, horafin, ubicacion, numinvitados,idcontrato FROM evento WHERE idevento = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
         
            ps.setString(1, idEvento);
      
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new EventoClass(
                        rs.getString("codigo"),
                        rs.getString("idevento"),
                        rs.getString("idcliente"),
                        rs.getString("nombre"),
                        rs.getString("tipo"),
                        rs.getString("conceptos"),
                        rs.getDate("fechainicio").toLocalDate(),
                        rs.getDate("fechafin").toLocalDate(),
                        rs.getTime("horainicio").toLocalTime(),
                        rs.getTime("horafin").toLocalTime(),
                        rs.getString("ubicacion"),
                        rs.getInt("numinvitados"),
                        rs.getString("idcontrato")
                    );
                }
            }
        }
         
        return null;
    }

    public void actualizarEvento(EventoClass evento) throws Exception {
        String sql = "SELECT modificar_evento(?,?,?,?,?,?,?,?,?,?,?,?)";
        
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
    
                
        ps.setString(1, evento.getIdEvento()); // p_idevento
        ps.setString(2, evento.getNombre());   // p_nombre
        ps.setString(3, evento.getTipoEventi()); // p_tipo
        ps.setDate(4, java.sql.Date.valueOf(evento.getFechaInicio())); // p_fechainicio
        ps.setDate(5, java.sql.Date.valueOf(evento.getFechaFin()));    // p_fechafin
        ps.setTime(6, java.sql.Time.valueOf(evento.getHoraInicio()));  // p_horainicio
        ps.setTime(7, java.sql.Time.valueOf(evento.getHoraFin()));     // p_horaFin
        ps.setString(8, evento.getUbicacion()); // p_ubicacion
        ps.setInt(9, evento.getCantidadInvitados()); // p_numinvitados
        ps.setString(10, evento.getConcepto()); // p_conceptos
        ps.setString(11, evento.getIdCliente()); // p_idcliente
        ps.setString(12, evento.getIdContrato()); // p_idcontrato

          ps.executeQuery();
        }
        
    }

public void eliminarEvento(String idEvento) throws Exception {
    String sql = "SELECT eliminar_evento(?)";


    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, idEvento);

        ps.executeQuery();

    } catch (SQLException e) {
        throw new Exception("❌ Error al eliminar evento: " + e.getMessage());
    }
}

    
}
