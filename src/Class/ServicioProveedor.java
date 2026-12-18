/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author luisa
 */
public class ServicioProveedor {
    private String codigoServicio;
    private String idProveedor;
    
    public  ServicioProveedor (String codigoServicio,String idProveedor){
       this.codigoServicio=codigoServicio;
        this.idProveedor=idProveedor;        
    }
    
    public String getIdProveedor() { return idProveedor; }
    public void setIdProveedor(String idProveedor) { this.idProveedor = idProveedor; }
    public String getCodigoServ() { return codigoServicio; }
    public void setCodigoServicior(String codigoServicio) { this.codigoServicio = codigoServicio; }
}
