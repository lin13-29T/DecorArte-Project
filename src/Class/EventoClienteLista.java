/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

import java.time.LocalDate;

/**
 *
 * @author luisa
 */
public class EventoClienteLista {
    private String idEvento;
    private String nombre;
    private String tipoEvento;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String ubicacion;
    private int cantidadInvitados;
    private String concepto;     
                                                    
    public  EventoClienteLista(String idEvento,String nombre,String tipoEvento,
                       LocalDate fechaInicio, LocalDate fechaFin,String ubicacion, int cantidadInvitados, String concepto) {
        this.idEvento = idEvento;
        this.nombre = nombre;
        this.tipoEvento=tipoEvento;
        this.concepto = concepto;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.ubicacion = ubicacion;
        this.cantidadInvitados = cantidadInvitados;
    }
      
    
    // Getters y Setters
    public String getIdEvento() { return idEvento; }
    public void setIdEvento(String idEvento) { this.idEvento = idEvento; }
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
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public int getCantidadInvitados() { return cantidadInvitados; }
    public void setCantidadInvitados(int cantidadInvitados) { this.cantidadInvitados = cantidadInvitados; }
     
}
