package app.domain.models;

import app.domain.enums.EstadoDevolucion;
import java.time.LocalDateTime;

// Solicitud de retorno de un producto de un pedido.
public class Devolucion {

    private long id;
    private Pedido pedido;
    private String motivo;
    private LocalDateTime fecha;
    private EstadoDevolucion estado;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public EstadoDevolucion getEstado() {
        return estado;
    }

    public void setEstado(EstadoDevolucion estado) {
        this.estado = estado;
    }
}
