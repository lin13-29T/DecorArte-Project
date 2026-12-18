/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */
import java.util.List;
import java.time.LocalDate;

public class ContratoClienteReporte {
    private String cliente;
    private String numContrato;
    private String nombreEvento;
    private LocalDate fechaContrato;
    private String terminos;
    private List<PagoClass> pagos;
    private List< ServicioContratadoReporte > servProductos;
    
    public ContratoClienteReporte(String cliente, String numContrato, String nombreEvento, LocalDate fechaContrato, String terminos, List<PagoClass> pagos, List< ServicioContratadoReporte > servProductos){
        this.cliente=cliente;
        this.numContrato=numContrato;
        this.nombreEvento=nombreEvento;
        this.fechaContrato=fechaContrato;
        this.terminos=terminos;
        this.pagos=pagos;
        this.servProductos=servProductos;
    }
    
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public  String getNumContrato() { return numContrato; }
    public void setNumContrato(String  numContrato) { this. numContrato =  numContrato; }
   public  String getNombreEvento() { return nombreEvento; }
    public void setNombreEvento(String nombreEvento) { this.nombreEvento= nombreEvento; }
    public LocalDate getFechaContrato() { return fechaContrato; }
    public void setFechaContrato(LocalDate fechaContrato) { this.fechaContrato = fechaContrato; }
     public String getTerminos() { return terminos; }
     public void setTerminos(String terminos) { this.terminos = terminos; }
      public List<PagoClass> getPagos() { return  pagos; }
     public void setPagos(List<PagoClass> pagos) { this.pagos = pagos; }
    public List< ServicioContratadoReporte> getServicios() { return  servProductos; }
     public void setServicios(List< ServicioContratadoReporte> servProductos) { this.servProductos= servProductos; }

}
