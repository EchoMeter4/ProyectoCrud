import java.util.Scanner;

public class Menu {
    ProductList productList;
    Stack<Accion> stackDeshacer;
    Stack<Accion> stackRehacer;
    Stack<Accion> logAcciones;

    // Clase Scanner importada, que se usa para leer la linea de comandos.
    Scanner scanner;
    boolean running;

    Menu() {
        running = true;
        productList = new ProductList();
        stackDeshacer = new Stack<>();
        stackRehacer = new Stack<>();
        logAcciones = new Stack<>();

        // Scanner con el input de la linea de comando.
        scanner = new Scanner(System.in);
    }

    public void start() {
        // Mantiene vivo al programa eternamente ya que salir no cuenta.
        while (running) {
            try {
                askInput();
            } catch (Exception e) {
                // Limpiar linea si no hace loop infinito.
                scanner.nextLine();
                System.out.println("Algo salió mal, intenta de nuevo.");
            }
        }
    }

    /**
     * Muestra las opciones del menu, pide una accion y redirige a las funciones.
     */
    public void askInput() {
        printOptions();

        System.out.print("Acción: ");
        int option = scanner.nextInt();

        switch (option) {
            case 1:
                agregar();
                break;
            case 2:
                eliminar();
                break;
            case 3:
                actualizar();
                break;
            case 4:
                deshacer();
                break;
            case 5:
                rehacer();
                break;
            case 6:
                log();
                break;
            case 7:
                imprimir();
                break;
            case 8:
                salir();
                break;
        }
        System.out.println();
    }

    public void eliminar() {
        System.out.println("Eliminar producto con...");
        int clave = pedirClave();

        Producto producto = this.productList.encontrarProducto(clave);

        if (producto == null) {
            System.out.printf("La clave '%d' no existe.%n", clave);
            return;
        }

        Accion accion = new Accion(
                "Eliminar",
                producto,
                productList.cloneList()
        );
        stackDeshacer.push(accion);
        logAcciones.push(accion);
        stackRehacer.clear();

        productList.eliminar(clave);
        System.out.println("Producto eliminado correctamente.");
    }

    public void deshacer() {
        if (stackDeshacer.isEmpty()) {
            System.out.println("No hay nada que deshacer!");
            return;
        }

        // Guardar el estado actual para poder rehacer.
        Accion accionActual = stackDeshacer.peek().value;
        Accion accionRehacer = new Accion(
                "Rehacer " + accionActual.operacion,
                null,
                productList.cloneList()
        );
        stackRehacer.push(accionRehacer);

        Node<Accion> ultimo = stackDeshacer.pop();

        productList = ultimo.value.snapshot;
        System.out.printf("Se ha revertido la acción (%s)%n", ultimo.value.operacion);

        Accion logUndo = new Accion(
                "Deshacer " + ultimo.value.operacion,
                null,
                productList.cloneList()
        );
        logAcciones.push(logUndo);
    }

    public void rehacer() {
        if (stackRehacer.isEmpty()) {
            System.out.println("No hay nada que rehacer!");
            return;
        }

        // Guardar el estado actual para que pueda volver a deshacerse.
        Accion accionActual = stackRehacer.peek().value;
        Accion accionDeshacer = new Accion(
                "Deshacer " + accionActual.operacion,
                null,
                productList.cloneList()
        );
        stackDeshacer.push(accionDeshacer);

        Node<Accion> accion = stackRehacer.pop();
        productList = accion.value.snapshot;
        System.out.printf("Se ha aplicado de nuevo la acción (%s)%n", accion.value.operacion);

        Accion logRedo = new Accion(
                "Rehacer " + accion.value.operacion,
                null,
                productList.cloneList()
        );
        logAcciones.push(logRedo);
    }

    public void log() {
        if (logAcciones.isEmpty()) {
            System.out.println("No hay acciones registradas.");
            return;
        }

        System.out.println("Log de transacciones:");
        Node<Accion> actual = logAcciones.peek();
        while (actual != null) {
            Accion a = actual.value;
            System.out.printf("%s - %s - %s%n", a.fecha, a.operacion, a.detallesObjeto);
            actual = actual.next;
        }
    }

    public void salir() {
        running = false;
    }

    public void printOptions() {
        System.out.println("Menu Principal");
        System.out.println("----PRODUCTOS----");
        System.out.println("[1] Agregar");
        System.out.println("[2] Eliminar");
        System.out.println("[3] Actualizar");
        System.out.println("[4] Deshacer");
        System.out.println("[5] Rehacer");
        System.out.println("[6] Log");
        System.out.println("[7] Imprimir");
        System.out.println("[8] Salir");
        System.out.println();
    }

    /**
     * Agregar producto al final de la lista.
     */
    public void agregar() {
        System.out.println("Introduce los datos del producto:");

        int clave = pedirClave();

        Producto producto = this.productList.encontrarProducto(clave);

        if (producto != null) {
            System.out.println("Error: Ya existe un producto con esa clave.");
            return;
        }

        String descripcion = pedirDescripcion();
        float precio = pedirPrecio();
        int stock = pedirStock();

        Producto productoNuevo = new Producto(clave, descripcion, precio, stock);

        Accion accion = new Accion(
                "Agregar",
                productoNuevo,
                productList.cloneList()
        );
        stackDeshacer.push(accion);
        logAcciones.push(accion);
        stackRehacer.clear();

        productList.push(productoNuevo);
    }

    /**
     * Actualizar producto en base a una clave proveida.
     */
    public void actualizar() {
        System.out.println("Actualizando producto con...");
        int clave = pedirClave();

        Producto producto = this.productList.encontrarProducto(clave);

        if (producto == null) {
            System.out.printf("La clave '%d' no existe.%n", clave);
            return;
        }

        System.out.println("Introduce los nuevos datos del producto:");
        String descripcion = pedirDescripcion();
        float precio = pedirPrecio();
        int stock = pedirStock();

        Accion accion = new Accion(
                "Actualizar",
                producto,
                productList.cloneList()
        );
        stackDeshacer.push(accion);
        logAcciones.push(accion);
        stackRehacer.clear();

        producto.descripcion = descripcion;
        producto.precio = precio;
        producto.stock = stock;
    }

    /**
     * Imprimir todos los productos de la lista.
     */
    public void imprimir() {
        System.out.println("Productos:");
        System.out.println(this.productList.toString());
    }

    public int pedirClave() {
        System.out.print("Clave: ");
        return scanner.nextInt();
    }

    public float pedirPrecio() {
        System.out.print("Precio: $");
        return scanner.nextFloat();
    }

    public String pedirDescripcion() {
        System.out.println("Descripción: ");
        scanner.nextLine();
        return scanner.nextLine();
    }

    public int pedirStock() {
        System.out.print("Stock: ");
        return scanner.nextInt();
    }
}