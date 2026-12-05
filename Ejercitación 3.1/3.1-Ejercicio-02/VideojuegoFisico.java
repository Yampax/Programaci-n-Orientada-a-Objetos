public class VideojuegoFisico extends ProductoGeek {

    private String plataforma;
    private double pesoGramos;

    // Constructor
    public VideojuegoFisico(String codigo, String nombre,
                            double precioBase, String plataforma,
                            double pesoGramos) {

        super(codigo, nombre, precioBase);

        this.plataforma = plataforma;
        this.pesoGramos = pesoGramos;

        System.out.println("Ejecutando constructor de VideojuegoFisico");
    }

    // Getters y Setters
    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public double getPesoGramos() {
        return pesoGramos;
    }

    public void setPesoGramos(double pesoGramos) {
        this.pesoGramos = pesoGramos;
    }
}
