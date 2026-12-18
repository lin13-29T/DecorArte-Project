/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */
public class DetallesEventoClass {
    private String codigoServicio;
    private String nombreServicio;
    private int cantidad;
    private String condiciones;
    private int precioNegociado;   
    private String idProveedor;
    private String nombreProveedor;


    public DetallesEventoClass(String codigoServicio, String nombreServicio, int precioNegociado, int cantidad, 
                               String condiciones, String idProveedor, String nombreProveedor) {
        this.codigoServicio = codigoServicio;
        this.nombreServicio = nombreServicio;
        this.cantidad = cantidad;
        this.precioNegociado = precioNegociado;
        this.condiciones = condiciones;
        this.idProveedor = idProveedor;
        this.nombreProveedor= nombreProveedor;
    }

    // Getters y Setters
    public String getCodigoServicio() { return codigoServicio; }
    public void setCodigoServicio(String codigoServicio) { this.codigoServicio = codigoServicio; }
    
    public String getNombreServicio() { return nombreServicio; }
    public void setNombreServicio(String nombreServicio) { this.nombreServicio = nombreServicio; }
    
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    
    public int getPrecioNegociado() { return precioNegociado; }
    public void setPrecioNegociado(int precioNegociado) { this.precioNegociado = precioNegociado; }
    
    public int getSubtotal() { return precioNegociado * cantidad; }
    
    public String getCondiciones() { return condiciones; }
    public void setCondiciones(String condiciones) { this.condiciones = condiciones; }
    
    public String getIdProveedor() { return idProveedor; }
    public void setIdProveedor(String idProveedor) { this.idProveedor = idProveedor; }
    
     public String getNombreProveedor() { return nombreProveedor; }
    public void setNombreProveedor(String nombreProveedor) { this.nombreProveedor = nombreProveedor; }
    

}
