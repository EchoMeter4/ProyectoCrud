public class Stack<T> {
    // Hacer variables privadas para que no puedan ser modificadas externamente.
    private Node<T> top;
    private int size;

    void ProductList() {
        // Constructor vacío por valores default, los elementos se agregan con push.
    }

    /**
     * Agregar nodo al final de la lista. Este nodo contiene el producto proveido.
     */
    public void push(T list) {
        if (top == null) {
            top = new Node<>(list);
        } else {
            top = new Node<>(list, top);
        }
        size++;
    }

    public Node<T> pop() {
        Node<T> returnValue = top;
        top = top.next;
        size--;

        return returnValue;
    }

    public Node<T> peek() {
        return top;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int getSize() {
        return size;
    }

    public void clear() {
        top = null;
        size = 0;
    }
}
