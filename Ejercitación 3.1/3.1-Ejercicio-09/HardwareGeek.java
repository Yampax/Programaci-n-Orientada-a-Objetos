public class HardwareGeek extends ProductoGeek {

    protected double precioCosto;
    private String numeroSerie;

    public HardwareGeek(String codigo, String nombre, double precioBase,
                        double precioCosto, String numeroSerie) {
        super(codigo, nombre, precioBase);
        this.precioCosto = precioCosto;
        this.numeroSerie = numeroSerie;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }
}
