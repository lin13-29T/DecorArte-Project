/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */
public class ClienteClass {
    private String numDocumento;
    private String nombre;
    private String apellido;
    private String direccion;
    private String telefono;     
    private String email;
    private boolean tratoPreferencial;
    private String tarifa;

    // Constructor con TODOS los campos (incluyendo teléfono)
    public ClienteClass(String numDocumento, String nombre, String apellido, 
                        String direccion, String telefono, String email, 
                        boolean tratoPreferencial,String tarifa) {
        this.numDocumento = numDocumento;
        this.nombre = nombre;
        this.apellido = apellido;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.tratoPreferencial = tratoPreferencial;
        this.tarifa=tarifa;
    }

    // Constructor sin teléfono (por si acaso)
    public ClienteClass(String numDocumento, String nombre, String apellido, 
                        String direccion, String email, boolean tratoPreferencial) {
        this.numDocumento = numDocumento;
        this.nombre = nombre;
        this.apellido = apellido;
        this.direccion = direccion;
        this.telefono = "";
        this.email = email;
        this.tratoPreferencial = tratoPreferencial;
    }

    // Getters y Setters CORRECTOS
    public String getNumDocumento() {
        return numDocumento;
    }

    public void setNumDocumento(String numDocumento) {
        this.numDocumento = numDocumento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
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

    public boolean getTratoPreferencial() {
        return tratoPreferencial;
    }

    public void setTratoPreferencial(boolean tratoPreferencial) {
        this.tratoPreferencial = tratoPreferencial;
    }
    
    public String getTarifa() {
        return tarifa;
    }

    public void setTrifa(String tarifa) {
        this.tarifa = tarifa;
    }
    
    // Método para obtener nombre completo
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
    
}