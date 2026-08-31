package app.domain.models;

import java.math.BigDecimal;

// Producto que requiere inventario y envio.
public class ProductoFisico extends Producto {

    private BigDecimal pesoKg;

    public BigDecimal getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(BigDecimal pesoKg) {
        this.pesoKg = pesoKg;
    }
}
