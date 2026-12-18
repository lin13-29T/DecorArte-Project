/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */
public class DetallesServiciosCOntratados {

   private String codigoServicio;
   private String nombre;
   private int cantidad;
   private int precioNegociado;
   private String condiciones;
   
   
   public  DetallesServiciosCOntratados (String codigoServicio,String nombre, int cantidad, int precioNegociado, String condiciones){
       this.codigoServicio=codigoServicio;
       this.nombre=nombre;
       this.cantidad=cantidad;
       this.condiciones=condiciones;
       this.precioNegociado=precioNegociado;
   }
   
    public String getCodigoServicio() { return codigoServicio; }
    public void setCodigoServicio(String codigoServicio) { this.codigoServicio = codigoServicio; }
    public  String getNombre() { return nombre; }
    public void setNumContrato(String  nombre) { this. nombre =  nombre; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) {
        this.cantidad= cantidad; }
     public int getPrecio() { return precioNegociado; }
    public void setPrecio(int precioNegociad) {
        this.precioNegociado= precioNegociad; }
    public String getCondicioneso() { return condiciones; }
    public void setCondiciones(String condiciones) { this.condiciones = condiciones; }
      public int getSubtotal() { return precioNegociado * cantidad; }
}


