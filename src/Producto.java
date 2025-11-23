public class Producto {
    public int clave;
    public String descripcion;
    public float precio;
    public int stock;

    public Producto(
            int clave,
            String descripcion,
            float precio,
            int stock
    ) {
        this.clave = clave;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
    }

    @Override
    public String toString() {
        return String.format(
                "[%d, %s, $%.2f, %d]",
                clave,
                descripcion,
                precio,
                stock
        );
    }
}
