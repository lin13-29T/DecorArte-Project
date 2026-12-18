/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */
public class ReporteEmpleadosEvento {
     private String nombreEvento;
    private String nombreEmpleado;
    private String cargo;
    private String departamento;
    private String responsabilidad;
    
    // Constructor
    public ReporteEmpleadosEvento(String nombreEvento, String nombreEmpleado, String cargo, String departamento, String responsabilidad) {
        this.nombreEvento = nombreEvento;
        this.nombreEmpleado=nombreEmpleado;
        this.cargo=cargo;
        this.departamento=departamento;
        this.responsabilidad=responsabilidad;
    }
    
     public String getNombreEvento() { return nombreEvento; }
     public void setNombreEvento(String nombreEvento) { this.nombreEvento = nombreEvento; }
     
      public String getNombre() { return nombreEmpleado; }
    public void setNombre(String nombre) { this.nombreEmpleado =nombreEmpleado; }
 
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
     
     public String getResponsabilidad() {
        return responsabilidad;
    }

    public void setResponsabilidad(String responsabilidad) {
        this.responsabilidad = responsabilidad;
    }
}
