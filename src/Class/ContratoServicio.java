/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */
public class ContratoServicio {
   private String codigoServicio;
   private String numContrato;
   private int cantidad;
   private int precioNegociado;
   private String condiciones;
   
   public ContratoServicio(String codigoServicio,String numContrato, int cantidad, int precioNegociado, String condiciones){
       this.codigoServicio=codigoServicio;
       this.cantidad=cantidad;
       this.condiciones=condiciones;
       this.numContrato=numContrato;
       this.precioNegociado=precioNegociado;
   }
   
    public String getCodigoServicio() { return codigoServicio; }
    public void setCodigoServicio(String codigoServicio) { this.codigoServicio = codigoServicio; }
    public  String getNumContrato() { return numContrato; }
    public void setNumContrato(String  numContrato) { this. numContrato =  numContrato; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) {
        this.cantidad= cantidad; }
     public int getPrecio() { return precioNegociado; }
    public void setPrecio(int precioNegociad) {
        this.precioNegociado= precioNegociad; }
    public String getCondicioneso() { return condiciones; }
    public void setCondiciones(String condiciones) { this.condiciones = condiciones; }
}
