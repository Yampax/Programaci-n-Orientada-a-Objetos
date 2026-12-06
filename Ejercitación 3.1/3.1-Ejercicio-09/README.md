Para resolver este ejercicio, agregué el modificador final al método calcularPrecioVenta() de VideojuegoFisico. Con esto comprobé que Java no permite sobrescribir un método que tiene ese modificador, ya que está protegido contra modificaciones en las subclases.

También creé la clase VerificadorGarantia, cuyo método analizarGarantia() recibe un objeto de tipo ProductoGeek. Dentro del método utilicé instanceof para identificar si el producto recibido es un videojuego físico o una consola de edición especial.

Después de comprobar el tipo, realicé el downcasting para acceder a los métodos propios de cada subclase, como la plataforma y el peso del videojuego, o la franquicia y el número de serie de la consola. De esta manera evité realizar conversiones incorrectas.

Por último, adapté la jerarquía de HardwareGeek para que herede de ProductoGeek. Esto fue necesario porque la consigna pide que analizarGarantia() reciba un ProductoGeek y pueda reconocer también una ConsolaEdicionEspecial.

Así pude comprobar el uso de instanceof, el downcasting seguro y la restricción que establece el modificador final en Java.
<img width="353" height="259" alt="image" src="https://github.com/user-attachments/assets/e626303e-7ed0-4a25-a6c4-b1736b3163c0" />
