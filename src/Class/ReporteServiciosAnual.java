/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */
public class ReporteServiciosAnual {
    private int anno;
    private String categoria;
    private int cantidad;
    private int montoTotal;
    
    public  ReporteServiciosAnual(int anno, String categoria, int cantidad,int montoTotal){
     this.anno=anno;
     this.categoria=categoria;
     this.cantidad=cantidad;
     this.montoTotal=montoTotal;
    }
    
     public int getAnno() { return anno; }
     public void setNombreEvento(int anno) { this.anno = anno; }
     
     public String getCategoria() { return categoria; }
      public void setCategoria(String categoria) { this.categoria = categoria; }
      
    public int getcantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    
    public int getMontoTotal() { return montoTotal; }
    public void setMontoTotal(int montoTotal) { this.montoTotal= montoTotal; }
}
