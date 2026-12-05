Para resolver este ejercicio, definí la clase HardwareGeek con los atributos precioCosto y numeroSerie, utilizando distintos modificadores de acceso para demostrar sus diferencias.

El atributo precioCosto tiene el modificador protected, por lo que puedo utilizarlo directamente desde ConsolaEdicionEspecial, ya que esta clase hereda de HardwareGeek.

En cambio, numeroSerie tiene el modificador private, lo que impide que la subclase acceda directamente a él. Para obtener su valor utilicé el método público getNumeroSerie(), que permite consultar el atributo sin modificar su encapsulamiento.

Finalmente, implementé el método calcularGananciaEstimada(), que utiliza el precio de costo y el precio de venta para calcular la ganancia. También agregué comentarios en el código para explicar por qué uno de los atributos puede utilizarse directamente y el otro necesita un getter.

<img width="300" height="131" alt="image" src="https://github.com/user-attachments/assets/946cba69-fb85-4be2-a388-78c6428aeb69" />
