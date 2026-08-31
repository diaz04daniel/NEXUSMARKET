package app.domain.models;

import app.domain.enums.EstadoVendedor;
import java.util.ArrayList;
import java.util.List;

// Usuario que registra y administra sus productos. Lo incorpora el administrador.
public class Vendedor extends Usuario {

    private String nombreComercial;
    private EstadoVendedor estadoVendedor;
    private List<Producto> catalogoProductos = new ArrayList<>();
    private List<Bodega> bodegas = new ArrayList<>();

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public EstadoVendedor getEstadoVendedor() {
        return estadoVendedor;
    }

    public void setEstadoVendedor(EstadoVendedor estadoVendedor) {
        this.estadoVendedor = estadoVendedor;
    }

    public List<Producto> getCatalogoProductos() {
        return catalogoProductos;
    }

    public void setCatalogoProductos(List<Producto> catalogoProductos) {
        this.catalogoProductos = catalogoProductos;
    }

    public List<Bodega> getBodegas() {
        return bodegas;
    }

    public void setBodegas(List<Bodega> bodegas) {
        this.bodegas = bodegas;
    }
}
