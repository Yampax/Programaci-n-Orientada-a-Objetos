public class Comic extends ProductoGeek {

    private int numeroTomo;

    // Constructor
    public Comic(String codigo, String nombre, double precioBase, int numeroTomo) {

        super(codigo, nombre, precioBase);

        this.numeroTomo = numeroTomo;
    }

    // Getter y Setter
    public int getNumeroTomo() {
        return numeroTomo;
    }

    public void setNumeroTomo(int numeroTomo) {
        this.numeroTomo = numeroTomo;
    }
}
