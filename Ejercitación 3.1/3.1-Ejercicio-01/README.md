Para resolver este ejercicio, definí la clase ProductoGeek como superclase, colocando en ella los atributos comunes a los productos, como el código, el nombre y el precio base. Utilicé el modificador protected para permitir que las clases derivadas puedan acceder a estos atributos.

Luego creé la clase Comic, que hereda de ProductoGeek mediante extends y agrega el atributo numeroTomo, ya que es una característica específica de los cómics.
En el constructor de Comic utilicé super() para inicializar los atributos heredados a través del constructor de la clase padre, evitando repetir código.

Finalmente, desde el método main instancié un objeto Comic y comprobé que podía acceder tanto a los atributos heredados mediante sus getters como al atributo propio de la clase. También realicé una modificación del precio utilizando su setter.

De esta manera, pude comprobar cómo funciona la herencia en Java, cómo se comparten características entre clases y cómo una subclase puede incorporar sus propios atributos y comportamientos.

<img width="231" height="108" alt="image" src="https://github.com/user-attachments/assets/d7a15a4d-6093-4fc7-a5a5-db9312965c17" />
