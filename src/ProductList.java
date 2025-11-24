public class ProductList {
    // Hacer variables privadas para que no puedan ser modificadas externamente.
    private Node<Producto> first;
    private Node<Producto> last;
    private int length;

    ProductList() {
        // Constructor vacío por valores default, los elementos se agregan con push.
    }

    /**
     * Agregar nodo al final de la lista. Este nodo contiene el producto proveido.
     */
    public void push(Producto productoNuevo) {
        Node<Producto> nodoProductoNuevo = new Node<>(productoNuevo);

        if (this.length == 0) {
            this.first = nodoProductoNuevo;
        } else {
            this.last.next = nodoProductoNuevo;
        }

        this.last = nodoProductoNuevo;
        this.length++;
    }

    /**
     * Encontrar un producto en una lista a partir de su clave.
     */
    public Producto encontrarProducto(int clave) {
        Node<Producto> actual = this.first;

        while (actual != null) {
            Producto productoNodo = actual.value;

            if (productoNodo.clave == clave)
                return productoNodo;

            actual = actual.next;
        }

        // En caso de no haber encontrado la clave.
        return null;
    }

    @Override
    public String toString() {
        String string = "";

        Node<Producto> actual = this.first;
        while (actual != null) {
            string += actual.value.toString() + "\n";

            actual = actual.next;
        }

        return string;
    }

    public int getLength() {
        return this.length;
    }

    public Node<Producto> getFirst() {
        return this.first;
    }

    public Node<Producto> getLast() {
        return this.last;
    }
}
