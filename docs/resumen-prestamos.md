# Diseño — Resumen y contador de préstamos (v1.3)

## Objetivo
Mostrar un resumen rápido del estado del catálogo: total de libros, libros disponibles y libros prestados.

## Reglas de cálculo
- **Total de libros**: tamaño actual de la colección en `Biblioteca`.
- **Disponibles**: libros con `disponible() == true`.
- **Prestados**: libros con `disponible() == false` (coincide con `total - disponibles`).

## Cambios previstos
- **`Biblioteca.java`**: añadir `contarTotal()`, `contarDisponibles()` y `contarPrestados()`.
- **`Main.java`**: añadir una opción en el menú para mostrar el resumen de préstamos.
- **`tests/BibliotecaTest.java` y `tests/evidencias-v1.3.md`**: comprobar los contadores tras altas, préstamos, devoluciones y eliminaciones.