import java.time.Instant;

public class Accion {
    String operacion;
    String fecha;
    String detallesObjeto;
    ProductList snapshot;

    Accion(String operacion, Producto objeto, ProductList snapshot) {
        this.operacion = operacion;
        this.fecha = Instant.now().toString();
        // Permite sin objeto para deshacer y rehacer.
        if (objeto != null) {
            this.detallesObjeto = objeto.toString();
        } else {
            this.detallesObjeto = "(sin objeto)";
        }
        this.snapshot = snapshot;
    }
}