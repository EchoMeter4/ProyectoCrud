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

    public void eliminar(int id) {
        if (first == null) {
            return;
        }

        Node<Producto> actual = this.first;
        Node<Producto> previo = null;

        // Buscar el nodo que contiene la clave indicada
        while (actual != null && actual.value.clave != id) {
            previo = actual;
            actual = actual.next;
        }

        // No se encontró la clave
        if (actual == null) {
            return;
        }

        // Si es el primer nodo
        if (previo == null) {
            first = actual.next;
        } else {
            previo.next = actual.next;
        }

        // Si era el último nodo
        if (actual == last) {
            last = previo;
        }

        length--;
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

    public ProductList cloneList() {
        ProductList newList = new ProductList();

        if (length == 0) return newList;

        Node<Producto> actual = this.first;

        // Copia profunda de los productos para que los snapshots no se modifiquen
        while (actual != null) {
            Producto p = actual.value;
            Producto copia = new Producto(p.clave, p.descripcion, p.precio, p.stock);
            newList.push(copia);
            actual = actual.next;
        }

        return newList;
    }
}