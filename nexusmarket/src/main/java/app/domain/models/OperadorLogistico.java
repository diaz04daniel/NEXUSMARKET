package app.domain.models;

import java.util.ArrayList;
import java.util.List;

// Usuario encargado de la operacion de bodegas y despachos.
public class OperadorLogistico extends Usuario {

    private List<Bodega> bodegasAsignadas = new ArrayList<>();

    public List<Bodega> getBodegasAsignadas() {
        return bodegasAsignadas;
    }

    public void setBodegasAsignadas(List<Bodega> bodegasAsignadas) {
        this.bodegasAsignadas = bodegasAsignadas;
    }
}
