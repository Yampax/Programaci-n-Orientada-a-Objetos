public class Main {

    public static void main(String[] args) {

        VideojuegoFisico videojuego = new VideojuegoFisico(
                "VG001",
                "God of War Ragnarok",
                75000,
                "PlayStation 5",
                120
        );

        ConsolaEdicionEspecial consola = new ConsolaEdicionEspecial(
                "CE001",
                "PlayStation 5 Edición God of War",
                900000,
                650000,
                "PS5-ED-2026",
                "God of War"
        );

        VerificadorGarantia verificador = new VerificadorGarantia();

        verificador.analizarGarantia(videojuego);
        verificador.analizarGarantia(consola);
    }
}
