package app.domain.models;

import app.domain.enums.TipoBodega;

// Lugar fisico donde se almacena el inventario.
public class Bodega {

    private long id;
    private String nombre;
    private TipoBodega tipo;
    private String ubicacion;
    private Vendedor vendedor;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoBodega getTipo() {
        return tipo;
    }

    public void setTipo(TipoBodega tipo) {
        this.tipo = tipo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }
}
