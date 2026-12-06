import java.util.List;

public class PromocionGeek {

    public void procesarLiquidacion(List<ProductoGeek> productos) {

        System.out.println("========== LIQUIDACIÓN DE STOCK ==========");

        for (ProductoGeek producto : productos) {

            double precioOriginal = producto.calcularPrecioVenta();
            double descuento = 0;

            if (producto instanceof Comic) {
                descuento = 0.10;

            } else if (producto instanceof FiguraColeccionable) {
                descuento = 0.05;
            }

            double montoDescuento = precioOriginal * descuento;
            double precioFinal = precioOriginal - montoDescuento;

            System.out.println("\nProducto: " + producto.getNombre());
            System.out.println("Precio original: $" + precioOriginal);
            System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
            System.out.println("Monto descontado: $" + montoDescuento);
            System.out.println("Precio final: $" + precioFinal);
        }

        System.out.println("\n==========================================");
    }
}
