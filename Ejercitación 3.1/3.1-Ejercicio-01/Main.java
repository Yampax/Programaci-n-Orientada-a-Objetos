public class Main {

    public static void main(String[] args) {

        // Crear un objeto Comic
        Comic comic = new Comic(
            "C001",
            "Batman: Año Uno",
            15000,
            1
        );

        // Acceder a los atributos heredados
        System.out.println("Código: " + comic.getCodigo());
        System.out.println("Nombre: " + comic.getNombre());
        System.out.println("Precio base: $" + comic.getPrecioBase());

        // Acceder al atributo propio de Comic
        System.out.println("Número de tomo: " + comic.getNumeroTomo());

        // Modificar un atributo heredado
        comic.setPrecioBase(18000);

        System.out.println("Nuevo precio: $" + comic.getPrecioBase());
    }
}
