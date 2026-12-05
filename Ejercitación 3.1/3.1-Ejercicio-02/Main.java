public class Main {

    public static void main(String[] args) {

        System.out.println("Creando un videojuego físico...\n");

        VideojuegoFisico videojuego = new VideojuegoFisico(
            "VG001",
            "God of War Ragnarok",
            75000,
            "PlayStation 5",
            120
        );

        System.out.println("\n--- Datos del videojuego ---");
        System.out.println("Código: " + videojuego.getCodigo());
        System.out.println("Nombre: " + videojuego.getNombre());
        System.out.println("Precio: $" + videojuego.getPrecioBase());
        System.out.println("Plataforma: " + videojuego.getPlataforma());
        System.out.println("Peso: " + videojuego.getPesoGramos() + " gramos");
    }
}
