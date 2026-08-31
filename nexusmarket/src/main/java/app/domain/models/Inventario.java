package app.domain.models;

import app.domain.enums.EstadoInventario;
import java.util.ArrayList;
import java.util.List;

// Existencia de un producto en una bodega. Vincula producto y bodega.
public class Inventario {

    private long id;
    private ProductoFisico producto;
    private Bodega bodega;
    private int cantidadDisponible;
    private int cantidadReservada;
    private EstadoInventario estado;
    private List<MovimientoInventario> movimientos = new ArrayList<>();

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public ProductoFisico getProducto() {
        return producto;
    }

    public void setProducto(ProductoFisico producto) {
        this.producto = producto;
    }

    public Bodega getBodega() {
        return bodega;
    }

    public void setBodega(Bodega bodega) {
        this.bodega = bodega;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    public int getCantidadReservada() {
        return cantidadReservada;
    }

    public void setCantidadReservada(int cantidadReservada) {
        this.cantidadReservada = cantidadReservada;
    }

    public EstadoInventario getEstado() {
        return estado;
    }

    public void setEstado(EstadoInventario estado) {
        this.estado = estado;
    }

    public List<MovimientoInventario> getMovimientos() {
        return movimientos;
    }

    public void setMovimientos(List<MovimientoInventario> movimientos) {
        this.movimientos = movimientos;
    }
}
