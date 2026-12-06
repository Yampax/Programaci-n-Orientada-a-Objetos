public class Main {

    public static void main(String[] args) {

        CarritoCompras carrito = new CarritoCompras();

        Comic comic = new Comic(
            "C001", "Batman: Año Uno", 15000, 1
        );

        FiguraColeccionable figura = new FiguraColeccionable(
            "FC001", "Figura de Spider-Man", 40000, true
        );

        IndumentariaGeek indumentaria = new IndumentariaGeek(
            "IG001", "Remera de Batman", 25000, "L", "Algodón"
        );

        carrito.agregarProducto(comic);
        carrito.agregarProducto(figura);
        carrito.agregarProducto(indumentaria);

        System.out.println("--- Productos agregados al carrito ---");
        System.out.println(comic);
        System.out.println(figura.getNombre());
        System.out.println(indumentaria);

        System.out.println("\nTotal del carrito: $" +
                           carrito.calcularTotalCarrito());
    }
}
