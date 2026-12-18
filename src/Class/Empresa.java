/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */
public class Empresa {
     private String nombre;
     private String direccionPostal;
     private String telefono;
     private String direccion;
     private String jefeRH;
     private String jefeContb;
     private String secreatario;
     private String email;
      private String logotipo;
     
     
     public Empresa(String nombre, String direccionPostal,String telefono, String direccion, String jefeRH, String jefeContb,String secreatario,String email,String logotipo){
         this.nombre=nombre;
         this.direccionPostal=direccionPostal;
         this.telefono=telefono;
         this.direccion=direccion;
         this.jefeRH=jefeRH;
         this.jefeContb=jefeContb;
         this.secreatario=secreatario;  
         this.email=email;
          this.logotipo = logotipo;
     }
     
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
      public String getDireccionP() { return direccionPostal; }
      public void setDireccionP(String direccionPostal) { this.direccionPostal =direccionPostal; }
    public String gettelefono() { return telefono; }
    public void settelefono(String telefono) { this.telefono = telefono; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
      public String getJefeRH() { return jefeRH; }
    public void setJefeRH(String jefeRH) { this.jefeRH = jefeRH; }
      public String getJefeCont() { return jefeContb; }
    public void setJefeCont(String jefeContb) { this.jefeContb =jefeContb; }
      public String getSecretario() { return secreatario; }
    public void setSecreatrio(String secretario) { this.secreatario =secreatario; }
      public String getEmail() { return email; }
    public void setEmail(String email) { this.email =email; }
     public String getLogotipo() { return logotipo; }
    public void setLogotipo(String logotipo) { this.logotipo = logotipo; }
     
}
