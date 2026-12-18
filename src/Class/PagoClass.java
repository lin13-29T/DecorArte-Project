/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

import java.time.LocalDate;
/**
 *
 * @author luisa
 */
import java.time.LocalDate;

public class PagoClass {
   // private String id;
    private LocalDate fecha;
    private int monto;
    private String estado;

    // Constructor
    public PagoClass( LocalDate fecha, int monto, String estado) {
        this.fecha = fecha;
        this.monto = monto;
        this.estado = estado;
    }

    // Getters y Setters
   // public String getId() { return id; }
   // public void setId(String id) { this.id = id; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public int getMonto() { return monto; }
    public void setMonto(int monto) { this.monto = monto; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

}
