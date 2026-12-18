/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */

public class DetallesProveedor {
    private String idProveedor;
    private String proveedor;
    private String direccion;
    private String telefono;
    private String email;
    private String tipoServicio;
    private String codigoServicio;
    private String producto;
    private String descripcion;
    private String categoria;
    private double precioUnitario;

    public DetallesProveedor(String idProveedor, String proveedor, String direccion,
                             String telefono, String email, String tipoServicio,
                             String codigoServicio, String producto, String descripcion,
                             String categoria, double precioUnitario) {
        this.idProveedor = idProveedor;
        this.proveedor = proveedor;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.tipoServicio = tipoServicio;
        this.codigoServicio = codigoServicio;
        this.producto = producto;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.precioUnitario = precioUnitario;
    }

    // Getters
    public String getIdProveedor() { return idProveedor; }
    public String getProveedor() { return proveedor; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public String getTipoServicio() { return tipoServicio; }
    public String getCodigoServicio() { return codigoServicio; }
    public String getProducto() { return producto; }
    public String getDescripcion() { return descripcion; }
    public String getCategoria() { return categoria; }
    public double getPrecioUnitario() { return precioUnitario; }
}
