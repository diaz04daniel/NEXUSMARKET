package app.domain.models;

import app.domain.enums.EstadoCarrito;
import java.util.ArrayList;
import java.util.List;

// Seleccion provisional de productos antes de confirmar la compra.
public class Carrito {

    private long id;
    private Comprador comprador;
    private EstadoCarrito estado;
    private List<ItemCarrito> items = new ArrayList<>();

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Comprador getComprador() {
        return comprador;
    }

    public void setComprador(Comprador comprador) {
        this.comprador = comprador;
    }

    public EstadoCarrito getEstado() {
        return estado;
    }

    public void setEstado(EstadoCarrito estado) {
        this.estado = estado;
    }

    public List<ItemCarrito> getItems() {
        return items;
    }

    public void setItems(List<ItemCarrito> items) {
        this.items = items;
    }
}
