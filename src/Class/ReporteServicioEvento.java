/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */

public class ReporteServicioEvento {
    private String nombreEvento;
    private String codigoServicio;
    private String nombreServicio;
    private String descripcion;
    private String categoria;
    private int precioUnitario;
    private String proveedor; 
    private int cantidad;
    
    // Constructor
    public ReporteServicioEvento(String nombreEvento, String codigoServicio, String nombreServicio,
                                 String descripcion, String categoria, int precioUnitario,
                                String proveedor,int cantidad) {
        this.nombreEvento = nombreEvento;
        this.codigoServicio = codigoServicio;
        this.nombreServicio = nombreServicio;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.precioUnitario = precioUnitario;
        this.cantidad=cantidad;
        this.proveedor = proveedor;
    }

    // Getters
    public String getNombreEvento() { return nombreEvento; }
    public String getCodigoServicio() { return codigoServicio; }
    public String getNombreServicio() { return nombreServicio; }
    public String getDescripcion() { return descripcion; }
    public String getCategoria() { return categoria; }
    public int getPrecioUnitario() { return precioUnitario; }
     public int getcantidad() { return cantidad; }
    public String getProveedor() { return proveedor; }

    // Setters
    public void setNombreEvento(String nombreEvento) { this.nombreEvento = nombreEvento; }
    public void setCodigoServicio(String codigoServicio) { this.codigoServicio = codigoServicio; }
    public void setNombreServicio(String nombreServicio) { this.nombreServicio = nombreServicio; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setPrecioUnitario(int precioUnitario) { this.precioUnitario = precioUnitario; }
     public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public void setProveedor(String proveedor) { this.proveedor = proveedor; }

 
}

