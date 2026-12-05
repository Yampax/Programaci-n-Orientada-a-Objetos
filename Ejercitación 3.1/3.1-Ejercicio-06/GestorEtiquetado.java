public class GestorEtiquetado {

    public void imprimirEtiqueta(ProductoGeek producto) {

        System.out.println("--- Etiqueta del producto ---");
        System.out.println("Nombre: " + producto.getNombre());
        System.out.println("Precio de venta: $" +
                           producto.calcularPrecioVenta());
        System.out.println();
    }
}
