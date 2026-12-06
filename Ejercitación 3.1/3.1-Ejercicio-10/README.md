Para resolver este ejercicio, creé la clase PromocionGeek, encargada de procesar una lista de productos y aplicar descuentos según su categoría.

Utilicé una lista de tipo ProductoGeek para poder almacenar diferentes objetos de la jerarquía, como cómics, figuras coleccionables e indumentaria. Dentro del método procesarLiquidacion() recorrí la lista con un bucle for-each y utilicé instanceof para identificar el tipo de cada producto.

Primero obtuve el precio de venta mediante calcularPrecioVenta(), respetando los posibles aumentos definidos en las subclases. Después calculé el descuento correspondiente: un 10% para los cómics, un 5% para las figuras coleccionables y ningún descuento para los demás productos.

Finalmente, mostré por consola el precio original, el porcentaje de descuento, el monto descontado y el precio final de cada artículo.

De esta manera pude integrar los conceptos de herencia, polimorfismo, sobrescritura de métodos y comprobación de tipos, utilizando una solución que permite procesar diferentes productos sin tener que crear un procedimiento independiente para cada categoría.

<img width="353" height="468" alt="image" src="https://github.com/user-attachments/assets/9c231278-8838-4452-ba7a-fe3d28b8ed47" />
