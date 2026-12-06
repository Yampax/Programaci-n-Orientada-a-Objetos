public class VideojuegoFisico extends ProductoGeek {

    private String plataforma;
    private double pesoGramos;

    public VideojuegoFisico(String codigo, String nombre, double precioBase,
                            String plataforma, double pesoGramos) {
        super(codigo, nombre, precioBase);
        this.plataforma = plataforma;
        this.pesoGramos = pesoGramos;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public double getPesoGramos() {
        return pesoGramos;
    }

    @Override
    public final double calcularPrecioVenta() {
        return getPrecioBase();
    }
}
