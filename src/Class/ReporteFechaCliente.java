/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */
import Class.EventoClienteLista;
import java.util.List;
import java.util.ArrayList;

public class ReporteFechaCliente {
    private String nombre;
    private String apellido;
    private String documento;
    private String direccion;
    private String telefono;
    private String email;
    private boolean tratoPreferencial;  
    private String tarifasDescuento;    
    private List<EventoClienteLista> eventos;  
    
    public ReporteFechaCliente( String nombre,String apellido, String documento, String direccion, String telefono, String email, boolean tratoPreferencial,String tarifasDescuento,List<EventoClienteLista> eventos){
        this.nombre=nombre;
        this.apellido=apellido;
        this.documento=documento;
        this.direccion=direccion;
        this.telefono=telefono;
        this.email=email;
        this.tratoPreferencial=tratoPreferencial;
        this.tarifasDescuento=tarifasDescuento;
        this.eventos=eventos;
    }
    
    public String getNumDocumento() {
        return documento;
    }

    public void setNumDocumento(String documento) {
        this.documento = documento;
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
    
    public String getTarifal() {
        return tarifasDescuento;
    }

    public void setTarifa(String tarifasDescuento) {
        this.tarifasDescuento = tarifasDescuento;
    }
    
    public List<EventoClienteLista>  getEventos() {
        return eventos;
    }

    public void setEventos(List<EventoClienteLista> eventos) {
        this.eventos = eventos;
    }
}
