/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */

import java.math.BigDecimal;

public class ServicioContratadoReporte {
    private String codigo;
    private String numeroContrato;
    private String nombreServicio;
    private String descripcion;
    private BigDecimal precioUnitario;
    private int precioNegociado;

    // Constructor
    public ServicioContratadoReporte (String codigo, String numeroContrato, String nombreServicio,
                              String descripcion, BigDecimal precioUnitario, int precioNegociado) {
        this.codigo = codigo;
        this.numeroContrato = numeroContrato;
        this.nombreServicio = nombreServicio;
        this.descripcion = descripcion;
        this.precioUnitario = precioUnitario;
        this.precioNegociado = precioNegociado;
    }

    // Getters y Setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(String numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getPrecioNegociado() {
        return precioNegociado;
    }

    public void setPrecioNegociado(int precioNegociado) {
        this.precioNegociado = precioNegociado;
    }

}

