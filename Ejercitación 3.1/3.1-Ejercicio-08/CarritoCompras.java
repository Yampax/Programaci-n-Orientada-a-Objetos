
import java.util.ArrayList;

public class CarritoCompras {

    private ArrayList<ProductoGeek> listaProductos;

    public CarritoCompras() {
        listaProductos = new ArrayList<>();
    }

    public void agregarProducto(ProductoGeek p) {
        listaProductos.add(p);
    }

    public double calcularTotalCarrito() {
        double total = 0;

        for (ProductoGeek producto : listaProductos) {
            total += producto.calcularPrecioVenta();
        }

        return total;
    }
}
