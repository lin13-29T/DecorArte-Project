/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */
import java.time.LocalDate;

public class ReporteModificacionesEnContratos {
    private String numContrato;
    private String cliente;
    private String evento;
    private String modificaciones;
    private LocalDate fechaModificacion;
    
    public ReporteModificacionesEnContratos(String numContrato, String cliente, String evento, String modificaciones,LocalDate fechaModificacion){
        this.numContrato=numContrato;
        this.cliente=cliente;
        this.evento=evento;
        this.modificaciones=modificaciones;
        this.fechaModificacion=fechaModificacion;
    }
    
    public String getNumeroContrato() { return numContrato; }
    public void setNumeroContrato(String numeroContrato) { this.numContrato = numContrato; }
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente =cliente; }
    public String getEvento() { return evento; }
    public void setEvento(String evento) { this.evento =evento; }
    public String getModificaciones() { return modificaciones; }
    public void setModificaciones(String modificaciones) { this.modificaciones=modificaciones; }
    public LocalDate getFecha() { return fechaModificacion; }
    public void setModificaciones(LocalDate fecha) { this.fechaModificacion=fechaModificacion; }
}
