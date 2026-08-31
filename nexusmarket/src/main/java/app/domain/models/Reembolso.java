package app.domain.models;

import app.domain.enums.EstadoReembolso;
import java.math.BigDecimal;
import java.time.LocalDateTime;

// Devolucion de dinero asociada a una devolucion aprobada.
public class Reembolso {

    private long id;
    private Devolucion devolucion;
    private BigDecimal monto;
    private LocalDateTime fecha;
    private EstadoReembolso estado;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Devolucion getDevolucion() {
        return devolucion;
    }

    public void setDevolucion(Devolucion devolucion) {
        this.devolucion = devolucion;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public EstadoReembolso getEstado() {
        return estado;
    }

    public void setEstado(EstadoReembolso estado) {
        this.estado = estado;
    }
}
