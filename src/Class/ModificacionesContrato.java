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
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
        
public class ModificacionesContrato {
    private String numContrato;
    private String modificaciones;
   private LocalDate fecha;
   
   private String usuario;             // Quién hizo la modificación
    private String tipoCambio; 
    
    public ModificacionesContrato(String numContrato,String modificaciones,LocalDate fecha){
        this.modificaciones=modificaciones;
        this.numContrato=numContrato;
        this.fecha=fecha;
    }
    
    
    
    public String getNumContrato() { return numContrato; }
    public void setNumContrato(String numContrato) { this.numContrato= numContrato; }
    public String getModificaciones() { return modificaciones; }
    public void setModificaciones(String modificaciones) { this.modificaciones=modificaciones; }
    public LocalDate getFecha() { return fecha; }
    public void setModificaciones(LocalDate fecha) { this.fecha=fecha; }
    
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getTipoCambio() {
        return tipoCambio;
    }

    public void setTipoCambio(String tipoCambio) {
        this.tipoCambio = tipoCambio;
    }

    // Métodos útiles
    public String getFechaFormateada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(formatter);
    }

    // Generar texto para mostrar en el historial
    public String getResumen() {
        StringBuilder sb = new StringBuilder();
        sb.append("[").append(getFechaFormateada()).append("] ");
        if (usuario != null && !usuario.isEmpty()) {
            sb.append("(").append(usuario).append(") ");
        }
        if (tipoCambio != null && !tipoCambio.isEmpty()) {
            sb.append("[").append(tipoCambio).append("] ");
        }
        sb.append(modificaciones);
        return sb.toString();
    }

    @Override
    public String toString() {
        return getResumen();
    }
}
