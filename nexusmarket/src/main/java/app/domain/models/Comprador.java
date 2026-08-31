package app.domain.models;

import app.domain.enums.EstadoComercial;
import java.util.ArrayList;
import java.util.List;

// Usuario que compra productos publicados.
public class Comprador extends Usuario {

    private EstadoComercial estadoComercial;
    private Direccion direccionPrincipal;
    private List<Direccion> direccionesAdicionales = new ArrayList<>();

    public EstadoComercial getEstadoComercial() {
        return estadoComercial;
    }

    public void setEstadoComercial(EstadoComercial estadoComercial) {
        this.estadoComercial = estadoComercial;
    }

    public Direccion getDireccionPrincipal() {
        return direccionPrincipal;
    }

    public void setDireccionPrincipal(Direccion direccionPrincipal) {
        this.direccionPrincipal = direccionPrincipal;
    }

    public List<Direccion> getDireccionesAdicionales() {
        return direccionesAdicionales;
    }

    public void setDireccionesAdicionales(List<Direccion> direccionesAdicionales) {
        this.direccionesAdicionales = direccionesAdicionales;
    }
}
