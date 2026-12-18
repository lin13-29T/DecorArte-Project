/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * /**
 * DTO para los servicios/productos contratados en un contrato
 * Corresponde a la tabla 'contrservi' de la BD
 
 * @author liz-elena
 */

public class ContratoServicioDTO {
    private String codigoServicio;      // FK a servicioproducto
    private String numeroContrato;      // FK a contrato
    private double precioNegociado;     // Precio negociado (puede diferir del catálogo)
    private int cantidad;
    private String condiciones;         // Condiciones especiales para este servicio
    
    // Campos adicionales para mostrar en GUI (no están en BD)
    private String nombreServicio;      // Nombre del servicio (join con servicioproducto)
    private String categoria;           // Categoría del servicio
    private double precioCatalogo;      // Precio original de catálogo

    // Constructor completo para BD
    public ContratoServicioDTO(String codigoServicio, String numeroContrato, 
                                double precioNegociado, int cantidad, String condiciones) {
        this.codigoServicio = codigoServicio;
        this.numeroContrato = numeroContrato;
        this.precioNegociado = precioNegociado;
        this.cantidad = cantidad;
        this.condiciones = condiciones;
    }

    // Constructor para mostrar en GUI (con datos del servicio)
    public ContratoServicioDTO(String codigoServicio, String nombreServicio, 
                                int cantidad, double precioNegociado, double subtotal) {
        this.codigoServicio = codigoServicio;
        this.nombreServicio = nombreServicio;
        this.cantidad = cantidad;
        this.precioNegociado = precioNegociado;
    }

    // Getters y Setters
    public String getCodigoServicio() {
        return codigoServicio;
    }

    public void setCodigoServicio(String codigoServicio) {
        this.codigoServicio = codigoServicio;
    }

    public String getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(String numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    public double getPrecioNegociado() {
        return precioNegociado;
    }

    public void setPrecioNegociado(double precioNegociado) {
        this.precioNegociado = precioNegociado;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getCondiciones() {
        return condiciones;
    }

    public void setCondiciones(String condiciones) {
        this.condiciones = condiciones;
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPrecioCatalogo() {
        return precioCatalogo;
    }

    public void setPrecioCatalogo(double precioCatalogo) {
        this.precioCatalogo = precioCatalogo;
    }

    // Método útil para calcular subtotal
    public double getSubtotal() {
        return precioNegociado * cantidad;
    }

    // Método para saber si hubo descuento respecto al catálogo
    public double getDescuento() {
        if (precioCatalogo > 0) {
            return precioCatalogo - precioNegociado;
        }
        return 0;
    }

    @Override
    public String toString() {
        return nombreServicio + " x" + cantidad + " = $" + getSubtotal();
    }
}