package app.domain.models;

import app.domain.enums.EstadoEnvio;
import java.time.LocalDateTime;

// Proceso logistico de un pedido con productos fisicos.
public class Envio {

    private long id;
    private Pedido pedido;
    private Bodega bodegaOrigen;
    private OperadorLogistico operador;
    private EstadoEnvio estado;
    private String direccionEntrega;
    private LocalDateTime fechaDespacho;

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

    public Bodega getBodegaOrigen() {
        return bodegaOrigen;
    }

    public void setBodegaOrigen(Bodega bodegaOrigen) {
        this.bodegaOrigen = bodegaOrigen;
    }

    public OperadorLogistico getOperador() {
        return operador;
    }

    public void setOperador(OperadorLogistico operador) {
        this.operador = operador;
    }

    public EstadoEnvio getEstado() {
        return estado;
    }

    public void setEstado(EstadoEnvio estado) {
        this.estado = estado;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }

    public LocalDateTime getFechaDespacho() {
        return fechaDespacho;
    }

    public void setFechaDespacho(LocalDateTime fechaDespacho) {
        this.fechaDespacho = fechaDespacho;
    }
}
