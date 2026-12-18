/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */
public class ProveedorCLase {

    private String idProveedor;
    private String nombre;
    private String direccion;
    private String tipoServicio;
    private String telefono;
    private String email;
    private String nombreResponsable;
    private String estado;

    // Constructor
    public ProveedorCLase (String idProveedor, String nombre, String direccion, String tipoServicio, String telefono, String email, String responsable, String estado) {
        this.idProveedor = idProveedor;
        this.nombre = nombre;
        this.direccion = direccion;
        this.tipoServicio = tipoServicio;
        this.telefono = telefono;
        this.email = email;
        this.nombreResponsable = responsable;
        this.estado=estado;
    }

    // Getters y Setters
    public String getIdProveedor() { 
        return idProveedor; 
    }
    public void setIdProveedor(String idProveedor) { 
        this.idProveedor = idProveedor; 
    }

    public String getNombre() { 
        return nombre; 
    }
    public void setNombre(String nombre) {
        this.nombre = nombre; 
    }

    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion; 
    }

    public String getTipoServicio() {
        return tipoServicio; 
    }
    public void setTipoServicio(String tipoServicio) { 
        this.tipoServicio = tipoServicio; 
    }

    public String getTelefono() {
        return telefono; 
    }
    public void setTelefono(String telefono) { 
        this.telefono = telefono;
    }

    public String getEmail() { 
        return email; 
    }
    public void setEmail(String email) {
        this.email = email; 
    }

    public String getResponsable() {
        return nombreResponsable;
    }
    public void setResponsable(String responsable) { 
        this.nombreResponsable = responsable;
    }
    
     public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) { 
        this.estado=estado;
    }
}



