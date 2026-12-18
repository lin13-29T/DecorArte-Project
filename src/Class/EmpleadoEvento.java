/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */

public class EmpleadoEvento {
    private String idEvento;
    private String idEmpleado;
    private String responsabilidad;

    public EmpleadoEvento() {}

    public EmpleadoEvento(String idEmpleado, String idEvento,String responsabilidad) {
        this.idEvento = idEvento;
        this.idEmpleado = idEmpleado;
        this.responsabilidad = responsabilidad;
    }

    public String getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(String idEvento) {
        this.idEvento = idEvento;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getResponsabilidad() {
        return responsabilidad;
    }

    public void setResponsabilidad(String responsabilidad) {
        this.responsabilidad = responsabilidad;
    }
}
