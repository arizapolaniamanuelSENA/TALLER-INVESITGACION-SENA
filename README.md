# Taller de Investigación — Métodos Abreviados y Sintaxis Comprimidas en Java

Este repositorio contiene ejemplos funcionales de 8 temas investigados en el taller
"Métodos Abreviados y Sintaxis Comprimidas en Java", cubriendo el mínimo de 5 ejemplos
solicitado en los entregables.

## Requisitos

- JDK 21 o superior (algunos ejemplos usan *records*, *sealed classes* y
  *pattern matching for switch*, disponibles desde Java 16, 17 y 21 respectivamente).

Verifica tu versión con:

```bash
java -version
javac -version
```

## Estructura del repositorio

```
src/
├── 01_operador_ternario/          Operador ternario (?:)
├── 02_expresiones_lambda/         Expresiones lambda
├── 03_api_streams/                API Streams (filter, map, collect)
├── 04_records/                    Records
├── 05_clases_selladas/            Clases selladas (sealed interfaces)
├── 06_pattern_matching_switch/    Pattern matching en switch (Java 21)
├── 07_try_with_resources/         Try-with-resources
└── 08_optional/                   Clase Optional
```

Cada carpeta contiene una clase `Main.java` independiente y autocontenida.

## Cómo compilar y ejecutar cada ejemplo

Desde la raíz del repositorio, entra a la carpeta del ejemplo que quieras probar y
compílalo con `javac`, luego ejecútalo con `java`:

```bash
cd src/01_operador_ternario
javac Main.java
java Main
```

Repite el mismo procedimiento para cualquier otra carpeta, por ejemplo:

```bash
cd src/03_api_streams
javac Main.java
java Main
```

## Descripción de cada ejemplo

| Carpeta | Tema | Qué demuestra |
|---|---|---|
| `01_operador_ternario` | Operador Ternario | Compara la forma tradicional (if-else) con la forma abreviada (`?:`) para asignar un mensaje según la edad. |
| `02_expresiones_lambda` | Expresiones Lambda | Compara un `Comparator` implementado con clase anónima frente a uno implementado con lambda; incluye un `Runnable` con lambda. |
| `03_api_streams` | API Streams | Filtra, transforma y calcula un promedio sobre una lista de personas usando `stream().filter().map().collect()`. |
| `04_records` | Records | Declara un `record Punto(int x, int y)` y muestra que genera automáticamente `toString()`, getters y `equals()`. |
| `05_clases_selladas` | Clases Selladas | Define una jerarquía cerrada `Figura` (`Circulo`, `Cuadrado`, `Triangulo`) con `sealed interface` y calcula el área de cada una. |
| `06_pattern_matching_switch` | Pattern Matching en Switch | Usa `switch` con patrones de tipo sobre una interfaz sellada para describir figuras sin `instanceof` ni casteo manual. |
| `07_try_with_resources` | Try-with-resources | Escribe y lee un archivo de texto, mostrando el cierre automático de los recursos sin bloque `finally`. |
| `08_optional` | Clase Optional | Busca un usuario en un `Map` y maneja la ausencia de valor con `Optional` en lugar de comprobaciones manuales de `null`. |

## Notas

- Todos los ejemplos son independientes entre sí: no comparten dependencias externas,
  solo la biblioteca estándar de Java (`java.base`).
- El ejemplo `07_try_with_resources` genera un archivo temporal `datos_temporales.txt`
  en el directorio de ejecución; puedes eliminarlo después de probar el ejemplo.
- Este repositorio complementa el documento `Taller_Investigacion_Java.docx`, donde se
  encuentra la investigación completa de los 20 temas (explicación, ventajas,
  desventajas, cuándo utilizarlos y comparación con la forma tradicional).
