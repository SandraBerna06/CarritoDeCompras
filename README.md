# CarritoDeCompras

Proyecto de refactorización en Java aplicando buenas prácticas de programación orientada a objetos.

## Objetivo

Mejorar un código inicial aplicando:

* Encapsulación
* Separación de responsabilidades
* Bajo acoplamiento
* Manejo de excepciones
* Uso de constantes
* Escalabilidad de estructuras de datos
* Documentación con Javadoc

## Estructura del proyecto

```
CarritoDeCompras
│
├── Main.java
├── CarritoDeCompras.java
├── Item.java
└── README.md
```

## Características implementadas

### Separación de responsabilidades

El programa principal se separa de la lógica del carrito.

### Encapsulación

Los atributos de `Item` son privados y se accede mediante getters y setters.

### Validación de datos

Se validan:

* precios negativos
* precios excesivos
* cantidades inválidas

En estos casos se lanzan excepciones `IllegalArgumentException`.

### Escalabilidad

Se usa `HashMap<String, Item>` en lugar de `ArrayList`.

Ventajas:

* Búsqueda más rápida
* Evita duplicados
* Escala mejor para grandes cantidades de productos

### Método toString()

Cada `Item` sabe cómo imprimirse.

### Manejo de excepciones

Se controla:

* eliminación de items inexistentes
* datos inválidos

### Cantidad de productos

Cada item incluye una propiedad `cantidad`.

## Ejemplo de salida

```
Detalle del carrito
----------------
Camiseta | Precio: €20.99 | Cantidad: 2 | Subtotal: €41.98
Pantalones | Precio: €34.99 | Cantidad: 1 | Subtotal: €34.99
----------------
Total: €76.97
```

## Autor

Sandra – Proyecto académico DAW
