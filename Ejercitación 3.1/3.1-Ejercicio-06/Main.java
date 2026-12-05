public class Main {

    public static void main(String[] args) {

        GestorEtiquetado gestor = new GestorEtiquetado();

        Comic comic = new Comic(
            "C001",
            "Batman: Año Uno",
            15000,
            1
        );

        FiguraColeccionable figura = new FiguraColeccionable(
            "FC001",
            "Figura de Spider-Man",
            40000,
            true
        );

        gestor.imprimirEtiqueta(comic);

        gestor.imprimirEtiqueta(figura);
    }
}
