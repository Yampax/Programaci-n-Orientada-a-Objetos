public class FiguraColeccionable extends ProductoGeek {

    private boolean esEdicionLimitada;

    public FiguraColeccionable(String codigo, String nombre,
                               double precioBase,
                               boolean esEdicionLimitada) {

        super(codigo, nombre, precioBase);
        this.esEdicionLimitada = esEdicionLimitada;
    }

    @Override
    public double calcularPrecioVenta() {
        if (esEdicionLimitada) {
            return getPrecioBase() * 1.25;
        }

        return getPrecioBase();
    }
}
