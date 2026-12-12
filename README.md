# Preentrega Java: Sistema de Gestión de Artículos

**Asignatura:** Programación Orientada a Objetos — Herencia, polimorfismo, clases abstractas y método `toString()`.

---

## 1. Objetivo del proyecto

Una empresa necesita desarrollar un sistema para administrar los artículos que comercializa. Actualmente trabaja con dos tipos de productos: **artículos electrónicos** y **artículos alimenticios**. Aunque ambos comparten información básica (código, nombre, precio y categoría), cada uno posee características particulares.

El objetivo de esta preentrega es desarrollar desde cero una **aplicación de consola en Java** aplicando los conceptos fundamentales de POO (registrar, consultar, modificar, listar y eliminar artículos) utilizando `ArrayList` para almacenar la información en memoria.

### Conceptos aplicados
* Clases, objetos, atributos y métodos.
* Encapsulamiento, constructores, getters y setters.
* Herencia mediante `extends`.
* Clases y métodos abstractos.
* Polimorfismo y sobrescritura de métodos (`@Override`).
* Utilización de `super` y `this`.
* Implementación del método `toString()`.
* Validaciones, estructuras de control y manejo de listas (`ArrayList`).

---

## 2. Estructura del Proyecto

* **Nombre del proyecto Java:** `herencia_polimorfismo_tostring`.
* **Paquetes principales:**
  * `com.techlab.articulo`.
  * `com.techlab.articulo.model`.

### Árbol de archivos
```text
herencia_polimorfismo_tostring
│
└── src
    │
    └── com.techlab.articulo
        │
        ├── App.java
        │
        └── model
            ├── Articulo.java
            ├── ArticuloElectronico.java
            ├── ArticuloAlimenticio.java
            └── Categoria.java
```

---

## 3. Modelo de Dominio (Clases)

### 3.1. Clase `Categoria`
* **Paquete:** `com.techlab.articulo.model`.
* **Atributos (privados):**
  * `codigo` (`int`): Identificador de la categoría.
  * `nombre` (`String`): Nombre de la categoría.
  * `descripcion` (`String`): Descripción de la categoría.
* **Métodos:** Constructor completo, getters, setters y `toString()` sobrescrito.

### 3.2. Clase Abstracta `Articulo`
* **Paquete:** `com.techlab.articulo.model`.
* **Atributos (privados):**
  * `codigo` (`int`): Identificador único del artículo.
  * `nombre` (`String`): Nombre del artículo.
  * `precio` (`double`): Precio del artículo.
  * `categoria` (`Categoria`): Categoría asociada.
* **Métodos Abstractos:**
  * `public abstract String getTipoArticulo();`
  * `public abstract String getDetalleEspecifico();`
* **Método `toString()`:** Sobrescrito para devolver código, nombre, precio, categoría, tipo y detalle específico.

### 3.3. Clase `ArticuloElectronico` (Hereda de `Articulo`)
* **Atributo propio:** `garantiaMeses` (`int`).
* **Métodos:**
  * Constructor con `super(...)` y `this`.
  * Getters y setters.
  * `getTipoArticulo()`: Retorna `"Electrónico"`.
  * `getDetalleEspecifico()`: Retorna la garantía en meses.
  * `nroTelMesaDeAyudaParaReclamos()`: Retorna `"0800-123-4567"`.
  * `toString()`: Utiliza `super.toString()` agregando `[subtipo electrónico]`.

### 3.4. Clase `ArticuloAlimenticio` (Hereda de `Articulo`)
* **Atributo propio:** `diasParaVencimiento` (`int`).
* **Métodos:**
  * Constructor con `super(...)` y `this`.
  * Getters y setters.
  * `getTipoArticulo()`: Retorna `"Alimenticio"`.
  * `getDetalleEspecifico()`: Retorna los días restantes para el vencimiento.
  * `toString()`: Utiliza `super.toString()` agregando `[subtipo alimenticio]`.

---

## 4. Clase Principal (`App.java`)

Contiene el método `main(String[] args)` para manejar la interacción por consola.

### Precarga de Categorías
El sistema precarga automáticamente 4 categorías en la lista `ArrayList<Categoria>` al iniciar:
1. **Electrónica:** Productos tecnológicos y electrónicos.
2. **Periféricos:** Accesorios para computadora.
3. **Alimentos:** Productos alimenticios.
4. **Limpieza:** Artículos de limpieza del hogar.

---

## 5. Menú de Consola

```text
======================================================
SISTEMA DE ARTÍCULOS - CLASE 4 (HERENCIA Y TO_STRING)
======================================================
1 - Ingresar artículo
2 - Listar artículos
3 - Consultar un artículo
4 - Modificar un artículo
5 - Eliminar un artículo
6 - Listar categorías
0 - Salir
======================================================
Ingrese una opción:
```

---

## 6. Funcionalidades del Sistema

1. **Ingresar artículo:** Submenú para seleccionar el tipo (Electrónico/Alimenticio). Almacena ambas opciones en un `ArrayList<Articulo>` aprovechando el polimorfismo.
2. **Listar artículos:** Recorre la lista con `for-each` e imprime los objetos mediante `System.out.println(articulo)` aprovechando `toString()`.
3. **Consultar un artículo:** Busca por código y muestra la información completa junto con `getDetalleEspecifico()`.
4. **Modificar un artículo:** Permite modificar nombre, precio, categoría y el atributo particular según la subclase utilizando `instanceof` y *casting*.
5. **Eliminar un artículo:** Busca un artículo por su código y lo remueve mediante `remove()`.
6. **Listar categorías:** Recorre y muestra todas las categorías cargadas.

---

## 7. Métodos Auxiliares Obligatorios

* `buscarArticuloPorCodigo(...)`: Devuelve el artículo o `null` si no existe.
* `buscarCategoriaPorCodigo(...)`: Devuelve la categoría o `null`.
* `pedirCategoriaExistente(...)`: Solicita y valida el código de categoría existente.
* `leerEntero(...)`: Lee un número con control de excepciones `try-catch` (`Integer.parseInt`).
* `leerEnteroNoNegativo(...)`: Valida enteros $\ge 0$.
* `leerDoubleNoNegativo(...)`: Valida `double` no negativos ni infinitos/NaN.
* `leerTextoNoVacio(...)`: Valida cadenas de texto no vacías aplicando `.trim()`.

---

## 8. Validaciones Integradas

* Manejo de opciones de menú inválidas.
* Validación contra códigos de artículos duplicados.
* Bloqueo de precios, garantías y días de vencimiento negativos.
* Control de entradas no numéricas o con formato incorrecto.

---

## 9. Condiciones de Entrega

* Ejecución 100% por consola en Java.
* Sin interfaz gráfica, bases de datos ni persistencia externa (todo se almacena en memoria).
* Cumplimiento estricto de los principios de POO: encapsulamiento, herencia, abstracción y polimorfismo.