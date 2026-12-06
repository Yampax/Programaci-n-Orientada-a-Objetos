public class MangaImportado extends Comic {

    private String paisOrigen;
    private double impuestoAduana;

    public MangaImportado(String codigo, String nombre,
                          double precioBase, int numeroTomo,
                          String paisOrigen, double impuestoAduana) {

        // Envía los datos al constructor de Comic.
        super(codigo, nombre, precioBase, numeroTomo);

        this.paisOrigen = paisOrigen;
        this.impuestoAduana = impuestoAduana;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public double getImpuestoAduana() {
        return impuestoAduana;
    }

    @Override
    public double calcularPrecioVenta() {

        // Reutiliza el cálculo heredado y suma el impuesto aduanero.
        return super.calcularPrecioVenta() + impuestoAduana;
    }
}
