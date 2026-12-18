/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author liz-elena
 */

import java.util.Date;
import java.time.LocalTime;
import java.time.LocalDate;

public class EventoClass {
    private String codigoEmp;
    private String idEvento;
    private String idCliente;
    private String nombre;
    private String tipoEvento;
    private String concepto;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private String ubicacion;
    private int cantidadInvitados;
    private String idContrato;

    public EventoClass(String idEvento,String codigoEmp, String idCliente, String nombre,String tipoEvento, String concepto,
                       LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin,
                       String ubicacion, int cantidadInvitados,String idContrato) {
          this.codigoEmp=codigoEmp;
        this.idEvento = idEvento;
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.tipoEvento=tipoEvento;
        this.concepto = concepto;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.ubicacion = ubicacion;
        this.cantidadInvitados = cantidadInvitados;
        this.idContrato=idContrato;
    }

    // Getters y Setters
    public String getIdEvento() { return idEvento; }
    public void setIdEvento(String idEvento) { this.idEvento = idEvento; }
      public String getCodigoEmp() { return codigoEmp; }
    public void setCodigoEmp(String codigoEmp) { 
        this.codigoEmp= codigoEmp; 
    }
    public String getIdCliente() { return idCliente; }
    public void setIdCliente(String idCliente) { this.idCliente = idCliente; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTipoEventi(){
        return tipoEvento;}
    public void setTipoEvento(String tipoEvento){
        this.tipoEvento=tipoEvento;}
    public String getConcepto() { return concepto; }
    public void setConcepto(String concepto) { this.concepto = concepto; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public int getCantidadInvitados() { return cantidadInvitados; }
    public void setCantidadInvitados(int cantidadInvitados) { this.cantidadInvitados = cantidadInvitados; }
     public String getIdContrato() { return idContrato; }
    public void setIdContrato(String idContrato) { this.idContrato = idContrato; }
}