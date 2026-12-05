public class FiguraColeccionable extends ProductoGeek {

    private boolean esEdicionLimitada;

    // Constructor
    public FiguraColeccionable(String codigo, String nombre,
                               double precioBase, boolean esEdicionLimitada) {

        super(codigo, nombre, precioBase);

        this.esEdicionLimitada = esEdicionLimitada;
    }

    // Getter y Setter
    public boolean isEsEdicionLimitada() {
        return esEdicionLimitada;
    }

    public void setEsEdicionLimitada(boolean esEdicionLimitada) {
        this.esEdicionLimitada = esEdicionLimitada;
    }

    // Sobrescritura del método
    @Override
    public double calcularPrecioVenta() {

        if (esEdicionLimitada) {
            return getPrecioBase() * 1.25;
        }

        return getPrecioBase();
    }
}
