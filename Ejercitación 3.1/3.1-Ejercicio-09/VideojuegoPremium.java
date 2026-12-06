public class VideojuegoPremium extends VideojuegoFisico {

    public VideojuegoPremium(String codigo, String nombre, double precioBase,
                             String plataforma, double pesoGramos) {
        super(codigo, nombre, precioBase, plataforma, pesoGramos);
    }

    // Esto genera un error de compilación porque el método es final.
    /*
    @Override
    public double calcularPrecioVenta() {
        return getPrecioBase() * 1.20;
    }
    */
}
