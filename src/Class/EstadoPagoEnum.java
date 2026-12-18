/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class;

/**
 *
 * @author liz-elena
 * Enum para los estados de pago de un contrato
 */
public enum EstadoPagoEnum {
    PENDIENTE("PENDIENTE", "Pendiente", "#ffc107"),      // Amarillo
    PAGADO("PAGADO", "Pagado", "#28a745"),               // Verde
    ATRASADO("ATRASADO", "Atrasado", "#dc3545"),         // Rojo
    CANCELADO("CANCELADO", "Cancelado", "#6c757d");      // Gris

    private final String codigo;
    private final String descripcion;
    private final String colorHex;

    // Constructor
    EstadoPagoEnum(String codigo, String descripcion, String colorHex) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.colorHex = colorHex;
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getColorHex() {
        return colorHex;
    }

    // Método para obtener el enum desde el código (para BD)
    public static EstadoPagoEnum fromCodigo(String codigo) {
        for (EstadoPagoEnum estado : values()) {
            if (estado.codigo.equalsIgnoreCase(codigo)) {
                return estado;
            }
        }
        return PENDIENTE; // Valor por defecto
    }

    // Método para obtener el enum desde la descripción
    public static EstadoPagoEnum fromDescripcion(String descripcion) {
        for (EstadoPagoEnum estado : values()) {
            if (estado.descripcion.equalsIgnoreCase(descripcion)) {
                return estado;
            }
        }
        return PENDIENTE;
    }

    // Verificar si está pagado
    public boolean isPagado() {
        return this == PAGADO;
    }

    // Verificar si está pendiente
    public boolean isPendiente() {
        return this == PENDIENTE;
    }

    // Verificar si está atrasado
    public boolean isAtrasado() {
        return this == ATRASADO;
    }

    // Verificar si está cancelado
    public boolean isCancelado() {
        return this == CANCELADO;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
