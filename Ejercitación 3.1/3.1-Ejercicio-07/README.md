Para resolver este ejercicio, partí de las clases ProductoGeek y Comic que ya había desarrollado. Luego creé MangaImportado como una subclase de Comic, agregando los atributos paisOrigen e impuestoAduana, que son propios de los mangas importados.

En el constructor utilicé super() para enviar los datos correspondientes al constructor de Comic. Este último se encarga de llamar al constructor de ProductoGeek, permitiendo inicializar correctamente los atributos de los tres niveles de la jerarquía.

También sobrescribí el método calcularPrecioVenta() utilizando @Override. Dentro de este método llamé a super.calcularPrecioVenta() para obtener el precio calculado por la clase padre y luego sumé el impuesto aduanero.

Finalmente, desde el main creé un objeto MangaImportado y comprobé que podía acceder a los atributos heredados y a los propios, además de obtener el precio final.

<img width="287" height="188" alt="image" src="https://github.com/user-attachments/assets/ed8164cd-c934-4767-89bc-e6170fc63983" />
