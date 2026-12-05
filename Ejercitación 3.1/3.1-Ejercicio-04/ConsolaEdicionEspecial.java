public class ConsolaEdicionEspecial extends HardwareGeek {

    private String nombreFranquicia;

    public ConsolaEdicionEspecial(double precioCosto,
                                  String numeroSerie,
                                  String nombreFranquicia) {

        super(precioCosto, numeroSerie);
        this.nombreFranquicia = nombreFranquicia;
    }

    public double calcularGananciaEstimada(double precioPVP) {

        // Se puede acceder directamente a precioCosto porque es protected.
        // Este modificador permite que las subclases accedan al atributo heredado.
        double ganancia = precioPVP - precioCosto;

        // No se puede acceder directamente a numeroSerie porque es private.
        // La siguiente línea produciría un error de compilación:
        // System.out.println(numeroSerie);

        // Para obtener su valor debemos utilizar el getter público de HardwareGeek.
        System.out.println("Número de serie: " + getNumeroSerie());

        return ganancia;
    }

    public String getNombreFranquicia() {
        return nombreFranquicia;
    }
}
