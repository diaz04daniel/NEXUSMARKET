package app.domain.models;

// Producto que se entrega de inmediato tras el pago.
public class ProductoDigital extends Producto {

    private String recursoDigital;

    public String getRecursoDigital() {
        return recursoDigital;
    }

    public void setRecursoDigital(String recursoDigital) {
        this.recursoDigital = recursoDigital;
    }
}
