public class IndumentariaGeek extends ProductoGeek {

    private String talle;
    private String material;

    public IndumentariaGeek(String codigo, String nombre, double precioBase,
                            String talle, String material) {
        super(codigo, nombre, precioBase);
        this.talle = talle;
        this.material = material;
    }

    @Override
    public double calcularPrecioVenta() {
        return super.calcularPrecioVenta();
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Talle: " + talle +
               ", Material: " + material;
    }
}
