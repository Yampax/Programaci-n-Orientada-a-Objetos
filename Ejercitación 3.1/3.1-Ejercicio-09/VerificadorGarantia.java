public class VerificadorGarantia {

    public void analizarGarantia(ProductoGeek p) {

        System.out.println("--- Análisis de garantía ---");
        System.out.println("Producto: " + p.getNombre());

        if (p instanceof VideojuegoFisico) {

            VideojuegoFisico videojuego = (VideojuegoFisico) p;

            System.out.println("Tipo: Videojuego físico");
            System.out.println("Plataforma: " + videojuego.getPlataforma());
            System.out.println("Peso: " + videojuego.getPesoGramos() + " gramos");

        } else if (p instanceof ConsolaEdicionEspecial) {

            ConsolaEdicionEspecial consola =
                    (ConsolaEdicionEspecial) p;

            System.out.println("Tipo: Consola de edición especial");
            System.out.println("Franquicia: " + consola.getNombreFranquicia());
            System.out.println("Número de serie: " + consola.getNumeroSerie());

        } else {
            System.out.println("No se reconoce un tipo específico de garantía.");
        }

        System.out.println();
    }
}
