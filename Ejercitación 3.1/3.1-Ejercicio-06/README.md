Para resolver este ejercicio, reutilicé las clases Comic y FiguraColeccionable, que heredan de ProductoGeek y cuentan con sus propias características.

Luego creé la clase GestorEtiquetado con el método imprimirEtiqueta(), cuyo parámetro es de tipo ProductoGeek. De esta manera, el método puede recibir objetos de distintas subclases sin necesidad de crear una versión diferente para cada tipo de producto.

Dentro del método utilizo getNombre() para obtener el nombre y calcularPrecioVenta() para consultar el precio correspondiente.

Finalmente, desde el main envié primero un objeto Comic y después una FiguraColeccionable al mismo método. Pude comprobar que, aunque ambos se reciben como referencias de tipo ProductoGeek, Java ejecuta el cálculo correspondiente al tipo real de cada objeto.
