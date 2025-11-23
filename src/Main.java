//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        agregarProductosPrueba(menu);
        menu.start();
    }

    public static void agregarProductosPrueba(Menu menu) {
        menu.productList.push(
                new Producto(
                        1,
                        "Perfume WhatsApp",
                        899,
                        1
                )
        );
        menu.productList.push(
                new Producto(
                        2,
                        "Perfume Facebook",
                        549,
                        10
                )
        );
        menu.productList.push(
                new Producto(
                        3,
                        "Perfume Instagram",
                        699,
                        6
                )
        );
    }
}