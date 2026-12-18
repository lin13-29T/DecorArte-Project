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
import Class.EstadoPagoEnum;

public class ContratoPagoDTO {
    private String id;
    private String numeroContrato;
    private LocalDate fecha;
    private double monto;
    private EstadoPagoEnum estado;  // ← Ahora usa el enum

    // Constructor con enum
    public ContratoPagoDTO(String id, String numeroContrato, LocalDate fecha, 
                           double monto, EstadoPagoEnum estado) {
        this.id = id;
        this.numeroContrato = numeroContrato;
        this.fecha = fecha;
        this.monto = monto;
        this.estado = estado;
    }

    // Constructor sin ID
    public ContratoPagoDTO(String numeroContrato, LocalDate fecha, 
                           double monto, EstadoPagoEnum estado) {
        this.numeroContrato = numeroContrato;
        this.fecha = fecha;
        this.monto = monto;
        this.estado = estado;
    }

    // Constructor desde String (para cuando vienen de BD)
    public ContratoPagoDTO(String id, String numeroContrato, LocalDate fecha, 
                           double monto, String estadoString) {
        this.id = id;
        this.numeroContrato = numeroContrato;
        this.fecha = fecha;
        this.monto = monto;
        this.estado = EstadoPagoEnum.fromCodigo(estadoString);
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(String numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public EstadoPagoEnum getEstado() {
        return estado;
    }
    
    public String getEstadoCodigo() {
        return estado.getCodigo();
    }

    public void setEstado(EstadoPagoEnum estado) {
        this.estado = estado;
    }
    
    public void setEstado(String estadoString) {
        this.estado = EstadoPagoEnum.fromCodigo(estadoString);
    }

    // Métodos útiles (delegan al enum)
    public boolean isPagado() {
        return estado.isPagado();
    }

    public boolean isPendiente() {
        return estado.isPendiente();
    }

    public boolean isAtrasado() {
        return estado.isAtrasado();
    }

    public boolean isCancelado() {
        return estado.isCancelado();
    }

    public String getColorEstado() {
        return estado.getColorHex();
    }

    public String getFechaFormateada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(formatter);
    }

    @Override
    public String toString() {
        return getFechaFormateada() + " - $" + monto + " - " + estado.getDescripcion();
    }
}