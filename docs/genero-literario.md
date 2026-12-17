# Diseño técnico — Género literario en los libros (v1.2)

## Objetivo
Incorporar el campo `genero` (género literario) en cada libro del catálogo de `Biblioteca-FP` para mejorar la clasificación y visualización de los libros.

## Requisitos funcionales
- Cada libro debe almacenar un género literario como texto no vacío.
- Si se intenta registrar un libro con género nulo, vacío o solo espacios, se lanzará `IllegalArgumentException`.
- El menú de consola debe solicitar el género al añadir un libro.
- Tanto el listado general como la búsqueda por título deben mostrar el género de cada libro.

## Clases y archivos afectados
- `src/main/java/biblioteca/Libro.java`: añadir atributo `genero`, parámetro en constructor, validación y método `getGenero()`.
- `src/main/java/biblioteca/Biblioteca.java`: actualizar `agregar(...)` para recibir el género del libro.
- `src/main/java/biblioteca/Main.java`: pedir el género al añadir un libro y mostrarlo al listar/buscar.
- `tests/BibliotecaTest.java`: añadir pruebas unitarias para el alta con género válido, rechazo de género inválido y conservación del género en las consultas.