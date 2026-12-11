# Prueba de Desarrollo en Java

**Autor:** Brayan Fonseca

---

## Descripción General

Este repositorio contiene la solución a una prueba práctica de programación en **Java**, organizada bajo el paquete base `com.campuslands.Ejercicios`. El proyecto está dividido en **dos partes principales** que evalúan tanto los fundamentos de lógica y estructuras de datos como el diseño de software orientado a objetos (POO) con arquitectura por capas y manejo de excepciones personalizadas:

1. **`PARTE_1` — Ejercicios de Lógica y Algoritmia:** Cinco programas independientes por consola que resuelven problemas clásicos de manipulación de arreglos, cadenas de texto, colecciones (`List`, `Map`) y validación de reglas.
2. **`PARTE_2` — Sistema de Gestión de Inventario y Ventas (*Tienda El Inventario*):** Aplicación interactiva por consola estructurada en capas (`model`, `service`, `exception` y `ui`) para administrar productos, categorías, control de stock y registro transaccional de ventas.

---

## Contenido y Estructura de la Carpeta

Dentro de esta carpeta se encuentra un proyecto estándar de **Java** (configurado para IntelliJ IDEA con código fuente en `src/`):

```text
Prueba_Java_Brayan_Fonseca/
├── Prueba_Java_Brayan_Fonseca.iml        # Configuración del módulo en IntelliJ IDEA
├── README.md                             # Documentación general del proyecto
└── src/
    └── com/
        └── campuslands/
            └── Ejercicios/
                ├── PARTE_1/              # Parte 1: 5 ejercicios algorítmicos independientes
                │   ├── Ejercicio1.java   # Estadísticas de un arreglo de enteros
                │   ├── Ejercicio2.java   # Verificador de palíndromos
                │   ├── Ejercicio3.java   # Contador de frecuencia de palabras
                │   ├── Ejercicio4.java   # Eliminación de elementos duplicados
                │   └── Ejercicio5.java   # Validador de reglas de contraseña
                │
                └── PARTE_2/              # Parte 2: Sistema de Inventario y Ventas (POO)
                    ├── Main.java         # Punto de entrada y carga de datos iniciales
                    ├── exception/        # Excepciones personalizadas de negocio
                    │   ├── ProductoDuplicadoException.java
                    │   ├── ProductoNoEncontradoException.java
                    │   └── StockInsuficienteException.java
                    ├── model/            # Entidades y enumeraciones del dominio
                    │   ├── Categoria.java
                    │   ├── DetalleVenta.java
                    │   ├── Producto.java
                    │   └── Venta.java
                    ├── service/          # Lógica de negocio de inventario y ventas
                    │   ├── InventarioService.java
                    │   └── VentaService.java
                    └── ui/               # Interfaz interactiva de consola
                        └── Menu.java
```

---

## Requisitos Previos y Compilación General

* **Java JDK:** Versión **14 o superior** (el proyecto fue desarrollado y probado sobre **OpenJDK / Temurin 25**, utilizando expresiones `switch` modernas y métodos como `String.isBlank()`).
* **IDE (Opcional):** IntelliJ IDEA, Eclipse o Visual Studio Code con extensión para Java.

### Compilar todo el proyecto desde la terminal

Si deseas compilar todas las clases de ambas partes desde la consola, abre una terminal en la carpeta raíz `Prueba_Java_Brayan_Fonseca` y ejecuta:

```bash
javac -encoding UTF-8 -sourcepath src -d out src/com/campuslands/Ejercicios/PARTE_1/*.java src/com/campuslands/Ejercicios/PARTE_2/Main.java
```

Esto generará todos los archivos `.class` compilados dentro de la carpeta `out/`, listos para ejecutarse individualmente con el comando `java`.

---

## Parte 1 (`PARTE_1`) — Ejercicios de Lógica y Algoritmia

La carpeta `src/com/campuslands/Ejercicios/PARTE_1` agrupa **cinco ejercicios independientes**. Cada clase cuenta con su propio método `main(String[] args)` que interactúa con el usuario mediante `Scanner` por consola, además de un método estático que encapsula la lógica principal del problema.

---

### Ejercicio 1: Estadísticas de un Arreglo (`Ejercicio1.java`)

* **¿De qué se trata?**
  Recibe un arreglo de números enteros ingresados por el usuario y muestra por pantalla el número **mayor**, el **menor**, el **promedio** (formateado con dos decimales) y la cantidad de números **pares**, sin utilizar `Streams` ni `Arrays.sort`.
* **¿Cómo funciona el código?**
  1. En `main`, solicita la cantidad de números a evaluar y llena un arreglo `int[]` pidiendo cada valor por teclado.
  2. El método `EstadisticasArreglo(int[] numeros)` valida primero que el arreglo no sea nulo ni esté vacío.
  3. Inicializa `mayor` y `menor` con el primer elemento (`numeros[0]`) y recorre el arreglo en un único ciclo `for-each`:
     * Compara cada elemento para actualizar `mayor` y `menor`.
     * Acumula la suma total de los elementos.
     * Verifica si el número es divisible entre 2 (`actual % 2 == 0`) para incrementar el contador de `pares`.
  4. Calcula el promedio convirtiendo la suma a `double` e imprime el resumen formateado con `System.out.printf` (`Locale.US`).
* **Ejemplo de salida:**
  ```text
  Mayor: 42 | Menor: 3 | Promedio: 18.50 | Pares: 2
  ```
* **¿Cómo se ejecuta?**
  * **Desde un IDE:** Abre `Ejercicio1.java` y presiona **Run** (`▶`) sobre el método `main`.
  * **Desde la terminal** (tras compilar en `out/`):
    ```bash
    java -cp out com.campuslands.Ejercicios.PARTE_1.Ejercicio1
    ```
    *(O directamente sin compilar previamente en Java 11+: `java src/com/campuslands/Ejercicios/PARTE_1/Ejercicio1.java`)*

---

### Ejercicio 2: Verificador de Palíndromo (`Ejercicio2.java`)

* **¿De qué se trata?**
  Determina si una palabra o frase ingresada por el usuario es un **palíndromo**, es decir, si se lee exactamente igual de izquierda a derecha que de derecha a izquierda, ignorando espacios en blanco y diferencias entre mayúsculas y minúsculas.
* **¿Cómo funciona el código?**
  1. En `main`, lee una línea completa de texto usando `scanner.nextLine()`.
  2. El método `esPalindromo(String texto)` verifica que el texto no sea `null` y normaliza la cadena convirtiéndola a minúsculas (`toLowerCase()`) y quitando todos los espacios (`replace(" ", "")`).
  3. Emplea la técnica de **dos punteros**: `inicio` (posición `0`) y `fin` (`Limpio.length() - 1`).
  4. En un ciclo `while (inicio < fin)`, compara los caracteres de ambos extremos (`charAt`). Si encuentra alguna diferencia retorna `false` de inmediato; si cruza toda la cadena sin diferencias, retorna `true`.
* **Ejemplo de uso:**
  * Entrada: `Anita lava la tina` → Salida: `Esto es un palíndromo.`
* **¿Cómo se ejecuta?**
  * **Desde un IDE:** Abre `Ejercicio2.java` y ejecuta su método `main`.
  * **Desde la terminal:**
    ```bash
    java -cp out com.campuslands.Ejercicios.PARTE_1.Ejercicio2
    ```

---

### Ejercicio 3: Contador de Palabras (`Ejercicio3.java`)

* **¿De qué se trata?**
  Recibe una frase o texto y calcula cuántas veces aparece cada palabra, devolviendo un mapa `Map<String, Integer>` sin distinguir entre mayúsculas y minúsculas.
* **¿Cómo funciona el código?**
  1. En `main`, solicita al usuario ingresar una frase completa por teclado.
  2. El método `ContadorPalabras(String texto)` crea un `LinkedHashMap<String, Integer>` para conservar el orden en que aparece cada palabra por primera vez.
  3. Si el texto es nulo o está en blanco (`isBlank()`), devuelve el mapa vacío.
  4. Convierte el texto a minúsculas, limpia espacios en los extremos (`trim()`) y divide las palabras usando la expresión regular `split("\\s+")` (que agrupa uno o múltiples espacios consecutivos).
  5. Recorre el arreglo de palabras y actualiza el conteo con `Conteo.merge(palabra, 1, Integer::sum)`.
  6. Finalmente imprime cada palabra junto con su frecuencia.
* **Ejemplo de uso:**
  * Entrada: `Hola mundo hola Java` → Salida: `hola: 2`, `mundo: 1`, `java: 1`.
* **¿Cómo se ejecuta?**
  * **Desde un IDE:** Abre `Ejercicio3.java` y ejecuta su método `main`.
  * **Desde la terminal:**
    ```bash
    java -cp out com.campuslands.Ejercicios.PARTE_1.Ejercicio3
    ```

---

### Ejercicio 4: Eliminar Duplicados (`Ejercicio4.java`)

* **¿De qué se trata?**
  Recibe un arreglo de números enteros y construye un **nuevo arreglo** eliminando cualquier número repetido, pero **conservando el orden exacto** en que cada elemento apareció por primera vez.
* **¿Cómo funciona el código?**
  1. En `main`, pregunta cuántos números se van a digitar y captura cada entero en el arreglo `UsuarioNumeros`.
  2. El método `EliminarDuplicados(int[] numeros)` utiliza una lista dinámica auxiliar (`ArrayList<Integer> unicos`).
  3. Recorre el arreglo recibido y, por cada número, comprueba con `!unicos.contains(num)` si aún no ha sido registrado; de ser así, lo añade a la lista.
  4. Convierte la lista de elementos únicos de vuelta a un arreglo primitivo `int[]` del tamaño exacto y lo retorna.
  5. Muestra en consola tanto el arreglo original como el arreglo resultante sin duplicados mediante `Arrays.toString(...)`.
* **Ejemplo de uso:**
  * Entrada: `[4, 2, 4, 1, 2, 9]` → Salida: `Sin Duplicar: [4, 2, 1, 9]`.
* **¿Cómo se ejecuta?**
  * **Desde un IDE:** Abre `Ejercicio4.java` y ejecuta su método `main`.
  * **Desde la terminal:**
    ```bash
    java -cp out com.campuslands.Ejercicios.PARTE_1.Ejercicio4
    ```

---

### Ejercicio 5: Validar Contraseña (`Ejercicio5.java`)

* **¿De qué se trata?**
  Evalúa si una contraseña ingresada cumple con cuatro políticas básicas de seguridad y, en caso de no ser válida, informa detalladamente **todas las reglas específicas que incumple**.
* **¿Cómo funciona el código?**
  1. El método `ValidarContrasena(String contrasena)` comprueba primero si la cadena es nula o vacía.
  2. Crea una lista `List<String> errores` para acumular los criterios faltantes:
     * **Longitud mínima:** Verifica si `contrasena.length() < 8`.
     * **Composición de caracteres:** Recorre `contrasena.toCharArray()` usando `Character.isUpperCase(c)`, `Character.isLowerCase(c)` y `Character.isDigit(c)` para activar banderas booleanas de mayúscula, minúscula y número.
  3. Si alguna bandera quedó en `false`, agrega el mensaje correspondiente a la lista de errores (`"Falta una letra mayuscula"`, `"Falta una letra minuscula"`, `"Falta un numero"`).
  4. Si `errores` está vacía, devuelve `"Valida"`; en caso contrario retorna `"No valida: "` seguido de todos los motivos unidos por coma (`String.join(", ", errores)`).
* **Ejemplo de uso:**
  * Entrada: `hola12` → Salida: `No valida: La contrasena debe tener como minimo 8 caracteres, Falta una letra mayuscula`
  * Entrada: `ClaveSegura9` → Salida: `Valida`
* **¿Cómo se ejecuta?**
  * **Desde un IDE:** Abre `Ejercicio5.java` y ejecuta su método `main`.
  * **Desde la terminal:**
    ```bash
    java -cp out com.campuslands.Ejercicios.PARTE_1.Ejercicio5
    ```

---

## Parte 2 (`PARTE_2`) — Sistema de Inventario y Ventas (*Tienda El Inventario*)

### ¿De qué se trata?

La carpeta `src/com/campuslands/Ejercicios/PARTE_2` implementa una aplicación completa de consola orientada a objetos para gestionar el catálogo de productos, las existencias (stock) y la facturación de ventas de una tienda (**Tienda El Inventario**). Aplica separación de responsabilidades mediante una arquitectura en capas y control de errores de negocio con excepciones propias.

---

### Funcionamiento y Arquitectura por Paquetes

#### 1. Capa de Modelos (`model/`)
Representa las entidades principales del dominio y sus invariantes:
* **`Categoria.java`:** Enumeración (`enum`) que define las categorías válidas de productos: `ALIMENTOS`, `BEBIDAS`, `ASEO` y `PAPELERIA`.
* **`Producto.java`:** Modela cada artículo de la tienda con `codigo` (inmutable, normalizado con `trim().toUpperCase()`), `nombre`, `categoria`, `precio` y `stock`. Valida en su constructor y *setters* que los textos no estén vacíos, que el precio sea mayor a `0` y que el stock no sea negativo. Incluye el método utilitario `LimpiarPrecio(double valor)` para formatear montos monetarios con separadores de miles (por ejemplo, `$3.500`).
* **`DetalleVenta.java`:** Representa una línea dentro de una venta, asociando un `Producto` con la `cantidad` comprada y calculando automáticamente su subtotal (`precio * cantidad`).
* **`Venta.java`:** Representa una transacción completada con un `numero` consecutivo, la `fecha` de creación (`LocalDateTime`) y la lista de `DetalleVenta` (protegida con copias defensivas). Calcula el monto total de la venta sumando los subtotales de sus detalles.

#### 2. Capa de Excepciones (`exception/`)
Define excepciones específicas (subclases de `RuntimeException`) para controlar reglas de negocio sin cerrar abruptamente la aplicación:
* **`ProductoDuplicadoException`:** Se lanza cuando se intenta registrar un producto cuyo código ya existe en el inventario.
* **`ProductoNoEncontradoException`:** Se lanza al buscar, actualizar stock, vender o eliminar un código inexistente o vacío.
* **`StockInsuficienteException`:** Se lanza cuando una venta o una reducción manual de inventario supera las unidades disponibles del producto.

#### 3. Capa de Servicios (`service/`)
Contiene toda la lógica de negocio en memoria:
* **`InventarioService.java`:** Administra los productos dentro de un `LinkedHashMap<String, Producto>` indexado por código. Provee operaciones para:
  * Agregar nuevos productos verificando que no haya códigos duplicados.
  * Buscar productos por código (sin importar si el usuario escribe en minúsculas o mayúsculas).
  * Listar todos los productos o filtrarlos por `Categoria`.
  * Actualizar el stock sumando ingresos o restando salidas (impidiendo que el stock resultante sea menor a `0`).
  * Eliminar productos por código.
  * Consultar productos con **stock bajo** respecto a un umbral mínimo indicado por el usuario.
  * Calcular el **valor monetario total del inventario** (suma de `precio * stock` de cada producto).
* **`VentaService.java`:** Gestiona el registro histórico de ventas y un contador consecutivo automático (`Venta #1`, `Venta #2`, ...).
  * Su método `registrarVenta(Map<String, Integer> items)` opera en **dos fases atómicas**:
    1. **Fase de validación:** Verifica que cada producto exista, que las cantidades sean mayores a `0` y que haya stock suficiente para **todos** los ítems solicitados, sin modificar aún el inventario. Si algún producto falla, aborta toda la venta lanzando la excepción correspondiente.
    2. **Fase de confirmación:** Una vez validados todos los productos, descuenta las unidades en `InventarioService`, registra la nueva `Venta` con la fecha actual y la añade al historial.
  * También calcula el acumulado histórico vendido mediante `totalVendido()`.

#### 4. Capa de Interfaz de Usuario (`ui/`) y Punto de Entrada (`Main.java`)
* **`Main.java`:** Instancia `InventarioService`, precarga **5 productos iniciales de prueba**, crea `VentaService` y lanza el menú interactivo (`menu.iniciar()`).

  | Código | Producto | Categoría | Precio | Stock Inicial |
  | :--- | :--- | :--- | ---: | ---: |
  | `P001` | Arroz 500 g | `ALIMENTOS` | `$3.500` | 20 |
  | `P002` | Gaseosa 1,5 L | `BEBIDAS` | `$4.200` | 12 |
  | `P003` | Cuaderno 100 hojas | `PAPELERIA` | `$5.000` | 3 |
  | `P004` | Jabón en barra | `ASEO` | `$2.800` | 15 |
  | `P005` | Leche 1 L | `ALIMENTOS` | `$4.500` | 2 |

* **`Menu.java`:** Gestiona el ciclo principal en consola, valida la lectura segura de enteros y decimales (aceptando coma o punto decimal) y ofrece las siguientes opciones:
  1. **Registrar producto:** Solicita código, nombre, categoría numérica, precio y stock inicial.
  2. **Buscar producto por código:** Solicita el código del producto (insensible a mayúsculas/minúsculas) y muestra su información o informa si no existe.
  3. **Listar productos:** Imprime la tabla completa del inventario actual.
  4. **Listar productos por categoría:** Filtra los productos según la categoría seleccionada (`ALIMENTOS`, `BEBIDAS`, `ASEO` o `PAPELERIA`).
  5. **Actualizar stock:** Permite sumar unidades (número positivo) o descontar unidades (número negativo) a un producto existente.
  6. **Eliminar producto:** Remueve un producto del catálogo a partir de su código.
  7. **Productos con stock bajo:** Lista los artículos cuyas existencias están por debajo del mínimo ingresado.
  8. **Registrar venta:** Permite agregar uno o varios productos indicando código y cantidad (acumulando cantidades si se repite el mismo código) hasta escribir `FIN`, descuenta el stock automáticamente e imprime el recibo detallado con su total.
  9. **Ver ventas realizadas:** Muestra el historial de facturas registradas junto con el total vendido acumulado.
  10. **Valor total del inventario:** Muestra el valor económico total de toda la mercancía disponible.
  * **`0`. Salir:** Finaliza la ejecución del sistema.

---

### ¿Cómo ejecutar la Parte 2?

#### Opción A: Desde IntelliJ IDEA ( u otro IDE )
1. Abre la carpeta `Prueba_Java_Brayan_Fonseca` como proyecto en tu IDE.
2. Dirígete al archivo `src/com/campuslands/Ejercicios/PARTE_2/Main.java`.
3. Haz clic en el botón **Run `Main.main()`** (`▶`).
4. Interactúa con el menú ingresando el número de la opción deseada en la consola.

#### Opción B: Desde la Terminal / Consola
1. Ubícate en la carpeta raíz `Prueba_Java_Brayan_Fonseca`.
2. Compila el sistema indicando `src` como ruta de código fuente:
   ```bash
   javac -encoding UTF-8 -sourcepath src -d out src/com/campuslands/Ejercicios/PARTE_2/Main.java
   ```
3. Ejecuta la clase principal `Main`:
   ```bash
   java -cp out com.campuslands.Ejercicios.PARTE_2.Main
   ```

---

## Partes Completadas y Alcance

* **Parte 1 — Ejercicios de lógica (1.1 a 1.5):** Completada en su totalidad (estadísticas de un arreglo sin `Streams` ni `Arrays.sort`, palíndromo, contador de palabras, eliminación de duplicados conservando orden y validador de contraseña).
* **Parte 2 — Mini proyecto: Inventario de una tienda (2.1 a 2.6):** Completada en su totalidad (modelos con validaciones, excepciones propias, `InventarioService`, `VentaService` atómico, menú interactivo a prueba de errores de entrada y datos iniciales precargados).
* **Parte 3 — Opcional:** No implementada; el desarrollo se enfocó en dejar las Partes 1 y 2 completamente funcionales, validadas y documentadas.

---

## Colecciones Utilizadas y Justificación

* **`LinkedHashMap<String, Producto>` (en `InventarioService`):**
  Se eligió una estructura `Map` porque cada producto cuenta con un código único (`P001`, `P002`, etc.) como identificador natural. Esto permite buscar productos por código, comprobar duplicados, actualizar stock y eliminar registros en tiempo constante `O(1)` sin tener que recorrer listas completas. Se optó específicamente por `LinkedHashMap` (en lugar de `HashMap`) para **preservar el orden de inserción** al listar el catálogo en pantalla.
* **`LinkedHashMap<String, Integer>` (en `Menu.registarVenta` y `Ejercicio3`):**
  En el registro de ventas permite asociar cada código de producto con las unidades solicitadas, acumulando cantidades automáticamente mediante `merge` si el usuario agrega el mismo código varias veces en una misma compra y conservando el orden en que fueron digitados. En el Ejercicio 3 cumple el mismo propósito para contar la frecuencia de cada palabra manteniendo el orden en que aparece por primera vez en el texto.
* **`ArrayList<T>` (en `VentaService`, `Venta`, `DetalleVenta`, `Ejercicio4` y `Ejercicio5`):**
  Se eligió `ArrayList` para almacenar el historial de ventas (`List<Venta>`) y las líneas de cada factura (`List<DetalleVenta>`) porque se trata de registros secuenciales ordenados cronológicamente, donde las operaciones principales son agregar elementos al final y recorrer la lista completa para imprimir facturas o calcular totales. Además, facilita retornar copias defensivas (`new ArrayList<>(...)`) para proteger el encapsulamiento de las clases.

---

## Dificultades Encontradas

* **Atomicidad en ventas con múltiples productos:** Garantizar que, si una venta incluye varios artículos y alguno no tiene stock suficiente, no quede descontado parcialmente el inventario de los productos anteriores. Se resolvió dividiendo `VentaService.registrarVenta` en dos etapas: primero se validan todos los códigos y existencias en memoria y, únicamente si todos cumplen, se procede a descontar el stock y guardar la venta.
* **Manejo de errores de entrada en consola con `Scanner`:** Evitar que la aplicación terminara abruptamente por `InputMismatchException` o `NumberFormatException` cuando el usuario ingresaba letras en campos numéricos. Se solucionó centralizando la lectura por líneas completas (`nextLine()`) en métodos auxiliares con conversión segura (`Integer.parseInt`, `Double.parseDouble`) dentro de ciclos `while` y bloques `try-catch`.
* **Formateo consistente de precios y facturas:** Presentar tanto el listado del inventario como el resumen de cada venta alineados en columnas y con formato de moneda (`$3.500`), lo cual se resolvió combinando `DecimalFormat` con `String.format`.

---

## Autor

* **Brayan Fonseca** — Desarrollo e implementación de las soluciones en Java.
