Para resolver este ejercicio, agregué el método toString() en la clase ProductoGeek para mostrar el código y el nombre de cada producto en una cadena de texto.

Después creé la clase IndumentariaGeek, que hereda de ProductoGeek y agrega los atributos talle y material, ya que son características propias de este tipo de producto.

En esta subclase también sobrescribí el método toString() utilizando @Override. Dentro del método llamé a super.toString() para recuperar la información que ya proporciona la clase padre y luego concatené los datos específicos de la indumentaria.

Finalmente, desde el main creé una remera coleccionable y la imprimí directamente con System.out.println(indumentaria). Así pude comprobar que Java ejecuta automáticamente el toString() correspondiente al tipo real del objeto.

<img width="553" height="48" alt="image" src="https://github.com/user-attachments/assets/d35193c1-d21e-42a8-97c8-0fefe0e06382" />
