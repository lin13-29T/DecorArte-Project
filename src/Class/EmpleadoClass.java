
/*

 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 
package Class;


 *
 * @author liz-elena
 
public class EmpleadoClass {
    
}
*/

package Class;

public class EmpleadoClass {
    private String codigo;
    private String numDocumento;
    private String nombre;
    private String apellido;
    private String cargo;
    private String departamento;
    private String direccion;
    private String telefono;
    private String email;

    public EmpleadoClass(String codigo,String numDocumento, String nombre, String apellido,
                         String cargo, String departamento, String direccion,
                         String telefono, String email) {
        this.codigo=codigo;
        this.numDocumento = numDocumento;
        this.nombre = nombre;
        this.apellido = apellido;
        this.cargo = cargo;
        this.departamento = departamento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
    }

    // Getters y Setters
     public String getCodigoo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo=codigo; }
    public String getNumDocumento() { return numDocumento; }
    public void setNumDocumento(String numDocumento) { this.numDocumento = numDocumento; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
   
    
    public String getNombreCompleto() { return nombre + " " + apellido; }
}
