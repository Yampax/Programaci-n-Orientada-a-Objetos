Para resolver este ejercicio, agregué el método calcularPrecioVenta() en la clase ProductoGeek, que devuelve el precio base del producto.

Luego creé la clase FiguraColeccionable, que hereda de ProductoGeek y contiene el atributo esEdicionLimitada para identificar si una figura pertenece a una edición especial.

En esta clase sobrescribí el método calcularPrecioVenta() utilizando @Override. Dentro del método incorporé una condición que verifica si la figura es de edición limitada. En caso afirmativo, se aplica un aumento del 25% sobre el precio base; de lo contrario, se mantiene el precio original.

Finalmente, en el main creé un producto geek estándar y una figura coleccionable limitada, e invoqué el mismo método en ambos objetos para comprobar que cada uno devuelve un resultado diferente.

De esta manera, pude comprobar cómo funciona la sobrescritura de métodos en Java y cómo una subclase puede adaptar un comportamiento heredado según sus propias características.

<img width="272" height="190" alt="image" src="https://github.com/user-attachments/assets/26cd7a8c-1f4d-4b12-b38d-ba880dc0fae1" />
