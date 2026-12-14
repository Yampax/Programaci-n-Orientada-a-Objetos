public class Main {

    public static void main(String[] args) {

        // Creamos el primer objeto
        Persona p1 = new Persona();

        p1.nombre = "Martín";
        p1.edad = 19;

        // Creamos el segundo objeto
        Persona p2 = new Persona();

        p2.nombre = "Lucía";
        p2.edad = 22;

        // Mostramos los datos
        System.out.println("--- Primera persona ---");
        System.out.println("Nombre: " + p1.nombre);
        System.out.println("Edad: " + p1.edad);

        System.out.println("\n--- Segunda persona ---");
        System.out.println("Nombre: " + p2.nombre);
        System.out.println("Edad: " + p2.edad);
    }
}
