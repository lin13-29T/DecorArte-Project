/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Class.DetallesServiciosCOntratados;
import Class.Empresa;
import Class.ProveedorCLase;
import Class.EventoClass;
import Class.ReporteServicioEvento;
import Class.ReporteEmpleadosEvento;
import Class.ReporteServiciosAnual;
import Class.ReporteModificacionesEnContratos;
import Class.ReporteFechaCliente;
import Class.EventoClienteLista;
import Class.ContratoClienteReporte;
import Class. ServicioContratadoReporte;
import Class.ContratoServicio;
import Class.PagoClass;
import Conection.ConnectionManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.time.LocalTime;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;

/**
 *
 * @author liz-elena
 */
public class ReportesDao {
 public Empresa reporteFichaEmpresa() throws Exception {
    Empresa emp = null;
    String sql = "SELECT * FROM reporte_ficha_empresa() AS f(" +
                 "nombre varchar, " +
                 "direccion varchar, " +
                 "logotipo varchar, " +
                 "telefono varchar, " +
                 "director_general varchar, " +
                 "jefe_rrhh varchar, " +
                 "jefe_contabilidad varchar, " +
                 "secretario_sindicato varchar, " +
                 "email varchar)";

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            String nombre = rs.getString("nombre");
            String direccionPostal = rs.getString("direccion");
            String telefono = rs.getString("telefono");
            String directorGeneral = rs.getString("director_general");
            String jefeRH = rs.getString("jefe_rrhh");
            String jefeContb = rs.getString("jefe_contabilidad");
            String secretario = rs.getString("secretario_sindicato");
            String email = rs.getString("email");
            String logotipo = rs.getString("logotipo"); 

            emp = new Empresa(nombre, direccionPostal, telefono,
                              directorGeneral, jefeRH, jefeContb,
                              secretario, email, logotipo);
        }
    }
    return emp;
}


public  ProveedorCLase reporteFichaProveedor(String idProveedor) throws Exception {
    ProveedorCLase prov = null;
    String sql = "SELECT *FROM reporte_ficha_proveedor(?) AS f(" +
                 "nombre varchar, " +
                 "tipo_servicio varchar, " +
                 "direccion varchar, " +
                 "telefono varchar, " +
                 "email varchar, " +
                 "nombrerespondable varchar) "; 
    
     System.out.print(idProveedor);
    
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        // Aquí asignas el parámetro 1
        ps.setString(1, idProveedor);
    
     try (
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            String nombre = rs.getString("nombre");
            String tiposerv=rs.getString("tipo_servicio");
            String direccion = rs.getString("direccion");
            String telefono = rs.getString("telefono");
            String email= rs.getString("email");
            String respon = rs.getString("nombrerespondable");

            prov = new ProveedorCLase(idProveedor,nombre,tiposerv,direccion,telefono,email,respon,null);
        }
    }
    }
    return prov;
}

public List<EventoClass> reporteEventosPeriodo(java.sql.Date inicio, java.sql.Date fin) {
    List<EventoClass> lista = new ArrayList<>();

    String sql = "SELECT * FROM reporte_eventos_periodo(?, ?) AS f("
              + "idevento VARCHAR,"
               + "nombre VARCHAR,"
               + "tipo_evento VARCHAR,"
               + "conceptos VARCHAR,"
               + "fechainicio DATE,"
               + "fechafin DATE,"
               + "horainicio TIME,"
               + "horafin TIME,"
               + "ubicacion VARCHAR,"
               + "numinvitados INT,"
               + "idcontrato VARCHAR)";

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setDate(1, inicio);
        ps.setDate(2, fin);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                EventoClass ev = new EventoClass(
                   
                   rs.getString("idevento"),
                        null,
                   null,
                    rs.getString("nombre"),
                    rs.getString("tipo_evento"),
                    rs.getString("conceptos"),
                    rs.getDate("fechainicio").toLocalDate(),
                    rs.getDate("fechafin").toLocalDate(),
                    rs.getTime("horainicio").toLocalTime(),
                    rs.getTime("horafin").toLocalTime(),
                    rs.getString("ubicacion"),
                    rs.getInt("numinvitados"),
                    rs.getString("idcontrato")
                );
                lista.add(ev);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}


public List<ReporteServicioEvento> reporteServiciosEvento(String idEvento) {
    List<ReporteServicioEvento> servicios = new ArrayList<>();

    String sql = "SELECT * FROM reporte_servicios_evento(?) AS f("
               + "evento VARCHAR,"
               + "cod_servicio VARCHAR,"
               + "servicio VARCHAR,"
               + "descripcion VARCHAR,"
               + "categoria VARCHAR,"
               + "preciounitario NUMERIC,"
               + "cantidad INT,"
               + "proveedor VARCHAR)";

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, idEvento);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
               ReporteServicioEvento ser = new ReporteServicioEvento(
                    rs.getString("evento"),
                    rs.getString("cod_servicio"),
                    rs.getString("servicio"),
                    rs.getString("descripcion"),
                    rs.getString("categoria"),
                    rs.getInt("preciounitario"),
                    rs.getString("proveedor"),
                    rs.getInt("cantidad")
                );
                servicios.add(ser);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return servicios;
}

public List<ReporteEmpleadosEvento> reporteEmpleadosEvento(String idEvento) {
    List<ReporteEmpleadosEvento> empleados = new ArrayList<>();

    String sql = "SELECT * FROM reporte_empleados_evento(?) AS f("
               + "evento VARCHAR,"
               + "empleado VARCHAR,"
               + "cargo VARCHAR,"
               + "departamento VARCHAR,"
               + "responsabilidad VARCHAR)";

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, idEvento);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
               ReporteEmpleadosEvento emp = new ReporteEmpleadosEvento(
                    rs.getString("evento"),
                    rs.getString("empleado"),
                    rs.getString("cargo"),
                    rs.getString("departamento"),
                    rs.getString("responsabilidad")
                );
                empleados.add(emp);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return empleados;
}

public List<ReporteServiciosAnual> reporteServiciosAnual(int anno) {
    List<ReporteServiciosAnual> servicios= new ArrayList<>();

     String sql = "SELECT * FROM reporte_consolidado_servicios_anual(?) AS f(" +
                     "anio INT, categoria VARCHAR, cantidad_utilizada INT, monto_total INT)";

      

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, anno);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
              ReporteServiciosAnual serv = new ReporteServiciosAnual(
                    rs.getInt("anio"),
                    rs.getString("categoria"),
                    rs.getInt("cantidad_utilizada"),
                    rs.getInt("monto_total")
                );
                servicios.add(serv);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return servicios;
}

public List<EventoClass> reporteModificacionesContrato(java.sql.Date inicio, java.sql.Date fin) {
    List<EventoClass> lista = new ArrayList<>();

    String sql = "SELECT * FROM reporte_eventos_periodo(?, ?) AS f("
               + "nombre VARCHAR,"
               + "tipo_evento VARCHAR,"
               + "conceptos VARCHAR,"
               + "fechainicio DATE,"
               + "fechafin DATE,"
               + "horainicio TIME,"
               + "horafin TIME,"
               + "ubicacion VARCHAR,"
               + "numinvitados INT,"
               + "idcontrato VARCHAR)";

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setDate(1, inicio);
        ps.setDate(2, fin);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                EventoClass ev = new EventoClass(
                   null,
                   null,
                  null,
                    rs.getString("nombre"),
                    rs.getString("tipo_evento"),
                    rs.getString("conceptos"),
                    rs.getDate("fechainicio").toLocalDate(),
                    rs.getDate("fechafin").toLocalDate(),
                    rs.getTime("horainicio").toLocalTime(),
                    rs.getTime("horafin").toLocalTime(),
                    rs.getString("ubicacion"),
                    rs.getInt("numinvitados"),
                    rs.getString("idcontrato")
                );
                lista.add(ev);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}

public List<ReporteModificacionesEnContratos> reporteModificacionesContratos(java.sql.Date inicio, java.sql.Date fin) {
    List<ReporteModificacionesEnContratos> lista = new ArrayList<>();

    String sql = "SELECT * FROM reporte_modificaciones_contratos(?, ?) AS f("
               + "numcontrato VARCHAR,"
               + "cliente VARCHAR,"
               + "evento VARCHAR,"
               + "modificacion VARCHAR,"
               + "fecha_modificacion DATE)";

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setDate(1, inicio);
        ps.setDate(2, fin);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                 ReporteModificacionesEnContratos mod = new  ReporteModificacionesEnContratos(
                    rs.getString("numContrato"),
                    rs.getString("cliente"),
                    rs.getString("evento"),
                    rs.getString("modificacion"),
                    rs.getDate("fecha_modificacion").toLocalDate()
                );
                lista.add(mod);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}

public ReporteFechaCliente reportFichaCliente(String documento) {
    String sql = "SELECT * FROM reporte_ficha_cliente(?) AS f("
               + " nombre VARCHAR,"
               + "apellido VARCHAR,"
               + " documento VARCHAR,"
               + "direccion VARCHAR,"
               + "telefono VARCHAR,"
               + "email VARCHAR,"
               + "tratoPreferencial BOOLEAN,"
               + "tarifa TEXT,"
               + "id VARCHAR,"
               + "nombre_evento VARCHAR,"
               + "tipo VARCHAR,"
               + "fechaInicio DATE,"
               + "fechaFin DATE,"
               +"ubicacion VARCHAR,"
               +"cantInvitados INT,"
               + "concepto VARCHAR)";
 
    
    List<EventoClienteLista> eventos=new ArrayList<>();
    ReporteFechaCliente ficha=null;

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, documento);
   
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                if(ficha==null){
                    ficha =new ReporteFechaCliente(
                     rs.getString("nombre"),
                     rs.getString("apellido"),
                     rs.getString("documento"),
                     rs.getString("direccion"),
                     rs.getString("telefono"),
                     rs.getString("email"),
                     rs.getBoolean("tratoPreferencial"),
                     rs.getString("tarifa"),
                     eventos       
                    );    
                }
                
                
                Date sqlFechaInicio = rs.getDate("fechaInicio");
               LocalDate fechaInicio = (sqlFechaInicio != null) ? sqlFechaInicio.toLocalDate() : null;

                Date sqlFechaFin = rs.getDate("fechaFin");
                LocalDate fechaFin = (sqlFechaFin != null) ? sqlFechaFin.toLocalDate() : null;
                
                eventos.add(new EventoClienteLista(
                 rs.getString("id"),
                 rs.getString("nombre_evento"),
                 rs.getString("tipo"),
                 fechaInicio,
                 fechaFin,
                 rs.getString("ubicacion"), 
                 rs.getInt("cantInvitados"),         
                 rs.getString("concepto")       
                ));
                
            }       }

    } catch (Exception e) {
        e.printStackTrace();
    }
    
  
    return ficha;
}

public List<ContratoClienteReporte> reportContratosCliente(String idCliente, Date inicio, Date fin) {
    List<ContratoClienteReporte> lista = new ArrayList<>();

    String sql = "SELECT * FROM reporte_contratos_cliente_periodo(?, ?, ?) AS f(" +
                 "nombre_cliente VARCHAR," +
                 "numero_contrato VARCHAR," +
                 "nombre_evento VARCHAR," +
                 "fechacontrato DATE," +
                 "cod_servicio VARCHAR," +
                 "nombre_servicio VARCHAR," +
                 "descripcion_producto VARCHAR," +
                 "preciounitario NUMERIC," +
                 "precio_negociado INT," +
                 "fecha_pago DATE," +
                 "monto_pago INT," +
                 "terminos TEXT)";

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, idCliente);
        ps.setDate(2, inicio);
        ps.setDate(3, fin);

        try (ResultSet rs = ps.executeQuery()) {
            ContratoClienteReporte contratoActual = null;
            String contratoPrevio = "";
            String ultimoPago = "";
            String ultimoServicio = "";

           while (rs.next()) {
    String numContrato = rs.getString("numero_contrato");

    // Si cambia el contrato, crear uno nuevo
    if (!numContrato.equals(contratoPrevio)) {
        Date sqlFechaContrato = rs.getDate("fechacontrato");
        LocalDate fechaContrato = (sqlFechaContrato != null) ? sqlFechaContrato.toLocalDate() : null;

        contratoActual = new ContratoClienteReporte(
            rs.getString("nombre_cliente"),
            numContrato,
            rs.getString("nombre_evento"),
            fechaContrato,
            rs.getString("terminos"),
            new ArrayList<>(),
            new ArrayList<>()
        );

        lista.add(contratoActual);
        contratoPrevio = numContrato;

        System.out.println("=== Contrato nuevo: " + numContrato + " ===");
        System.out.println("Cliente: " + rs.getString("nombre_cliente"));
        System.out.println("Evento: " + rs.getString("nombre_evento"));
        System.out.println("Fecha contrato: " + fechaContrato);
        System.out.println("Términos: " + rs.getString("terminos"));
    }

    // Pago: verificar manualmente si ya existe
    if (contratoActual != null) {
        boolean existePago = false;

        /*for (PagoClass p : contratoActual.getPagos()) {
            if (p.getId().equals(idPago)) {
                existePago = true; // encontrado
            }
        }*/

        if (!existePago) {
            Date sqlFechaPago = rs.getDate("fecha_pago");
            LocalDate fechaPago = (sqlFechaPago != null) ? sqlFechaPago.toLocalDate() : null;

            PagoClass pago = new PagoClass( fechaPago, rs.getInt("monto_pago"), null);
            contratoActual.getPagos().add(pago);
            System.out.println("  Pago agregado: " + " - Monto: " + rs.getInt("monto_pago"));
        }
    }

    // Servicio: verificar manualmente si ya existe
    if (rs.getString("cod_servicio") != null && contratoActual != null) {
        String codServicio = rs.getString("cod_servicio");
        boolean existeServicio = false;

        for (ServicioContratadoReporte s : contratoActual.getServicios()) {
            if (s.getCodigo().equals(codServicio)) {
                existeServicio = true; // encontrado
            }
        }

        if (!existeServicio) {
            ServicioContratadoReporte servicio = new ServicioContratadoReporte(
                codServicio,
                numContrato,
                rs.getString("nombre_servicio"),
                rs.getString("descripcion_producto"),
                rs.getBigDecimal("preciounitario"),
                rs.getInt("precio_negociado")
            );
            contratoActual.getServicios().add(servicio);
            System.out.println("  Servicio agregado: " + codServicio + " - " + rs.getString("nombre_servicio"));
        }
    }
           }
        }


    } catch (Exception e) {
        e.printStackTrace();
    }

    System.out.println("Contratos encontrados: " + lista.size());
    return lista;
}






//metodoS para autocompletar

public List<String> obtenerListaProveedores() throws SQLException {
    List<String> proveedores = new ArrayList<>();
    String sql = "SELECT nombre, idproveedor FROM proveedor ORDER BY nombre";

    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            // Combinas nombre + código para mostrar en el combo
            String item = rs.getString("nombre") + " - " + rs.getString("idproveedor");
            proveedores.add(item);
        }
    }
    return proveedores;
}

public List<String> obtenerListaClientes() throws SQLException {
    List<String> clientes = new ArrayList<>();
    String sql = "SELECT nombre, numdocumento FROM cliente ORDER BY nombre";
  
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            // Combinas nombre + código para mostrar en el combo
            String item = rs.getString("nombre") + " - " + rs.getString("numdocumento");
            clientes.add(item);
        }
    }
    return clientes;
}

public List<String> obtenerListaEventos() throws SQLException {
    List<String> eventos = new ArrayList<>();
    String sql = "SELECT nombre, idevento FROM evento ORDER BY nombre";
  
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            // Combinas nombre + código para mostrar en el combo
            String item = rs.getString("nombre") + " - " + rs.getString("idevento");
            eventos.add(item);
        }
    }
    return eventos;
}

public List<String> obtenerTarifas() throws SQLException {
    List<String> tarifas = new ArrayList<>();
    String sql = "SELECT idtarifa, descripcion FROM tarifa ORDER BY idtarifa";
  
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            // Combinas nombre + código para mostrar en el combo
            String item = rs.getString("idtarifa") + " - " + rs.getString("descripcion");
            tarifas.add(item);
        }
    }
    return tarifas;
}

}
