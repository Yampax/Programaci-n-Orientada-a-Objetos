import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<ProductoGeek> productos = new ArrayList<>();

        Comic comic = new Comic(
                "C001", "Batman: Año Uno", 15000, 1
        );

        FiguraColeccionable figura = new FiguraColeccionable(
                "FC001", "Figura de Spider-Man", 40000, true
        );

        IndumentariaGeek indumentaria = new IndumentariaGeek(
                "IG001", "Remera de Batman", 25000, "L", "Algodón"
        );

        productos.add(comic);
        productos.add(figura);
        productos.add(indumentaria);

        PromocionGeek promocion = new PromocionGeek();

        promocion.procesarLiquidacion(productos);
    }
}
