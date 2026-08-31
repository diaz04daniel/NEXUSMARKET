package app.domain.models;

import app.domain.enums.TipoMovimiento;
import java.time.LocalDateTime;

// Registro de un cambio en las existencias de un inventario.
public class MovimientoInventario {

    private long id;
    private TipoMovimiento tipo;
    private int cantidad;
    private LocalDateTime fecha;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public TipoMovimiento getTipo() {
        return tipo;
    }

    public void setTipo(TipoMovimiento tipo) {
        this.tipo = tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}
