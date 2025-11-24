import java.util.Scanner;

public class Menu {
    ProductList productList;

    // Clase Scanner importada, que se usa para leer la linea de comandos.
    Scanner scanner;
    boolean running;

    Menu() {
        running = true;
        productList = new ProductList();

        // Scanner con el input de la linea de comando.
        scanner = new Scanner(System.in);
    }

    public void start(){
        // Mantiene vivo al programa eternamente ya que salir no cuenta.
        while (running) {
            try {
                askInput();
            } catch(Exception e) {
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
            case 8:
                salir();
                break;
        }
        System.out.println();
    }

    public void eliminar() {

    }

    public void deshacer() {
    }

    public void rehacer() {

    }

    public void log() {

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
            System.out.printf("La clave '%d' no existe.", clave);
            return;
        }

        System.out.println("Introduce los nuevos datos del producto:");
        producto.descripcion = pedirDescripcion();
        producto.precio = pedirPrecio();
        producto.stock = pedirStock();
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
