/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author liz-elena
 */


public class ServicioProductoClass {
    private String codigo;
    private String nombre;
    private String descripcion;
    private String categoria;
    private double precio;
    private boolean esTercero;
    private String idProveedor;
  
    public ServicioProductoClass(String codigo, String nombre, String descripcion, String categoria,double precio, boolean esTercero,String idProveedor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.categoria=categoria;
        this.precio = precio;
        this.esTercero = esTercero;
        this.idProveedor=idProveedor;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria=categoria; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public boolean isEsTercero() { return esTercero; }
    public void setEsTercero(boolean esTercero) { this.esTercero = esTercero; }
    public String getIdProveedor() { return idProveedor; }
    public void setIdProveedor(String idProveedor) { this.idProveedor =idProveedor; } 
}