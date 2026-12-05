public class Main {

    public static void main(String[] args) {

        // Crear un producto geek estándar
        ProductoGeek producto = new ProductoGeek(
            "PG001",
            "Mouse Gamer",
            20000
        );

        // Crear una figura coleccionable de edición limitada
        FiguraColeccionable figura = new FiguraColeccionable(
            "FC001",
            "Figura de Spider-Man",
            40000,
            true
        );

        // Mostrar precios de venta
        System.out.println("--- Producto Geek ---");
        System.out.println("Nombre: " + producto.getNombre());
        System.out.println("Precio de venta: $" + producto.calcularPrecioVenta());

        System.out.println("\n--- Figura Coleccionable ---");
        System.out.println("Nombre: " + figura.getNombre());
        System.out.println("Edición limitada: " + figura.isEsEdicionLimitada());
        System.out.println("Precio de venta: $" + figura.calcularPrecioVenta());
    }
}
