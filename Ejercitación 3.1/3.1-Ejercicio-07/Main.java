public class Main {

    public static void main(String[] args) {

        MangaImportado manga = new MangaImportado(
            "MI001",
            "One Piece",
            20000,
            105,
            "Japón",
            5000
        );

        System.out.println("--- Manga importado ---");
        System.out.println("Código: " + manga.getCodigo());
        System.out.println("Nombre: " + manga.getNombre());
        System.out.println("Número de tomo: " + manga.getNumeroTomo());
        System.out.println("País de origen: " + manga.getPaisOrigen());
        System.out.println("Precio base: $" + manga.getPrecioBase());
        System.out.println("Impuesto aduanero: $" + manga.getImpuestoAduana());

        System.out.println("Precio de venta final: $" +
                           manga.calcularPrecioVenta());
    }
}
