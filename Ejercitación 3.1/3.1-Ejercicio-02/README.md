Para resolver este ejercicio, utilicé la clase ProductoGeek del ejercicio anterior como superclase y creé VideojuegoFisico como subclase, agregando los atributos específicos plataforma y pesoGramos.

En el constructor de VideojuegoFisico utilicé super(codigo, nombre, precioBase) como primera instrucción para llamar al constructor de la clase padre y reutilizar la inicialización de los atributos heredados.

También agregué mensajes de control en ambos constructores para poder identificar el orden en el que se ejecutan. Al crear un objeto VideojuegoFisico, comprobé que primero se ejecuta el constructor de ProductoGeek y después el de VideojuegoFisico.

Esto sucede porque Java necesita inicializar primero la parte correspondiente a la superclase antes de completar la construcción de la subclase.

De esta manera, pude comprobar cómo funciona la cadena de constructores en Java y entender la importancia de utilizar super() para mantener correctamente la inicialización de los objetos.

<img width="412" height="256" alt="image" src="https://github.com/user-attachments/assets/ebe31856-84f9-4632-b42b-10bc82137c84" />
