Para resolver este ejercicio, creé la clase CarritoCompras con un atributo ArrayList<ProductoGeek>, que me permite almacenar diferentes tipos de productos dentro de una misma colección.

Implementé el método agregarProducto() para incorporar los productos al carrito y calcularTotalCarrito() para recorrer la lista mediante un bucle for-each y acumular los precios de venta.

Al utilizar ProductoGeek como tipo de referencia, puedo agregar objetos de sus distintas subclases, como Comic, FiguraColeccionable e IndumentariaGeek, sin necesitar una lista diferente para cada una.

Además, al llamar a calcularPrecioVenta() sobre cada producto, Java ejecuta el método correspondiente al tipo real del objeto. Por ejemplo, en el caso de la figura coleccionable se aplica el aumento del 25%, mientras que los demás productos mantienen su precio base.

Finalmente, desde el método main agregué los tres productos al carrito y mostré el total acumulado por consola. Así pude comprobar cómo se combinan las colecciones, la herencia y el polimorfismo en Java.

<img width="441" height="100" alt="image" src="https://github.com/user-attachments/assets/a10e773e-4a71-4e00-a456-1e4c621d9135" />
