/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author liz-elena
 */

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import Class.ContratoServicio;

public class ContratoClass {
    private String numeroContrato;   
    private LocalDate fechaContrato;
    private String codigoEmp = "empDec"; 
    private String idCliente;
    private String terminos;
    private String idEvento;       

    private String estado = "ACTIVO";

    private List<ContratoServicio> serviciosContratados = new ArrayList<>();
    private List<ContratoPagoDTO> cronogramaPagos = new ArrayList<>();
    private List<ModificacionesContrato> historialModificaciones = new ArrayList<>();

    private ClienteClass cliente;
    private EventoClass evento;

    // Constructor completo (cuando se recupera desde la BD con numeroContrato)
    public ContratoClass(String numeroContrato, LocalDate fechaContrato, String idCliente, String terminos, String idEvento) {
        this.numeroContrato = numeroContrato;
        this.fechaContrato = fechaContrato;
        this.idCliente = idCliente;
        this.terminos = terminos;
        this.idEvento = idEvento;
    }

   // Getters
    public String getNumeroContrato() { return numeroContrato; }
    public LocalDate getFechaContrato() { return fechaContrato; }
    public String getCodigoEmp() { return codigoEmp; }
    public String getIdCliente() { return idCliente; }
    public String getTerminos() { return terminos; }
    public String getIdEvento() { return idEvento; }
    public String getEstado() { return estado != null ? estado : "ACTIVO"; }
    public ClienteClass getCliente() { return cliente; }
    public EventoClass getEvento() { return evento; }
    public List<ContratoServicio> getServiciosContratados() { return serviciosContratados; }
    public List<ContratoPagoDTO> getCronogramaPagos() { return cronogramaPagos; }
    public List<ModificacionesContrato> getHistorialModificaciones() { return historialModificaciones; }

    // Setters
    public void setNumeroContrato(String numeroContrato) { this.numeroContrato = numeroContrato; }
    public void setFechaContrato(LocalDate fechaContrato) { this.fechaContrato = fechaContrato; }
    public void setCodigoEmp(String codigoEmp) { this.codigoEmp = codigoEmp; }
    public void setIdCliente(String idCliente) { this.idCliente = idCliente; }
    public void setTerminos(String terminos) { this.terminos = terminos; }
    public void setIdEvento(String idEvento) { this.idEvento = idEvento; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setCliente(ClienteClass cliente) { this.cliente = cliente; }
    public void setEvento(EventoClass evento) { this.evento = evento; }
    public void setServiciosContratados(List<ContratoServicio> servicios) { this.serviciosContratados = servicios; }
    public void setCronogramaPagos(List<ContratoPagoDTO> pagos) { this.cronogramaPagos = pagos; }
    public void setHistorialModificaciones(List<ModificacionesContrato> mods) { this.historialModificaciones = mods; }

    public void agregarServicio(ContratoServicio s) { this.serviciosContratados.add(s); }
    public void agregarPago(ContratoPagoDTO p) { this.cronogramaPagos.add(p); }
    public void agregarModificacion(ModificacionesContrato m) { this.historialModificaciones.add(m); }

    // Cálculos
    public double getTotalContrato() {
        return serviciosContratados.stream()
            .mapToDouble(s -> s.getPrecio() * s.getCantidad())
            .sum();
    }

    public double getTotalPagado() {
        return cronogramaPagos.stream()
            .filter(ContratoPagoDTO::isPagado)
            .mapToDouble(ContratoPagoDTO::getMonto)
            .sum();
    }

    public double getSaldoPendiente() {
        return getTotalContrato() - getTotalPagado();
    }

    // Helpers para la GUI
    public String getFechaContratoFormateada() {
        if (fechaContrato == null) return "Sin fecha";
        return fechaContrato.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public String getEstadoTexto() {
        return estado != null ? estado : "ACTIVO";
    }
}
