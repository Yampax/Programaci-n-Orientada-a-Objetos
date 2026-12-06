public class ConsolaEdicionEspecial extends HardwareGeek {

    private String nombreFranquicia;

    public ConsolaEdicionEspecial(String codigo, String nombre,
                                  double precioBase, double precioCosto,
                                  String numeroSerie, String nombreFranquicia) {
        super(codigo, nombre, precioBase, precioCosto, numeroSerie);
        this.nombreFranquicia = nombreFranquicia;
    }

    public String getNombreFranquicia() {
        return nombreFranquicia;
    }

    public double calcularGananciaEstimada(double precioPVP) {
        return precioPVP - precioCosto;
    }
}
