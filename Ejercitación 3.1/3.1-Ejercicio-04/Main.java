public class Main {

    public static void main(String[] args) {

        ConsolaEdicionEspecial consola = new ConsolaEdicionEspecial(
            300000,
            "PS5-ED-2026",
            "God of War"
        );

        double precioPVP = 450000;

        System.out.println("--- Consola de edición especial ---");
        System.out.println("Franquicia: " + consola.getNombreFranquicia());

        double ganancia = consola.calcularGananciaEstimada(precioPVP);

        System.out.println("Precio de venta: $" + precioPVP);
        System.out.println("Ganancia estimada: $" + ganancia);
    }
}
