# Diseño: Búsqueda de libros por título (v1.1)

## Objetivo
Permitir a los usuarios localizar libros dentro del catálogo de la biblioteca introduciendo su título completo o una parte del mismo.

## Requisitos funcionales
- **Búsqueda parcial:** Si el usuario busca "Quijote", debe encontrar "Don Quijote de la Mancha".
- **Insensible a mayúsculas/minúsculas:** Buscar "quijote" o "QUIJOTE" debe devolver los mismos resultados.
- **Sin coincidencias:** Si ningún libro coincide con el texto introducido, el sistema informará al usuario sin lanzar errores.
- **Texto vacío:** Si se introduce una cadena vacía o solo espacios, se avisará de que el criterio no es válido.

## Diseño técnico y clases afectadas
- **`Biblioteca.java`:** Añadir el método `buscarPorTitulo(String texto)` que devuelve una lista (`List<Libro>`) con los libros cuyo título contenga el texto buscado en minúsculas.
- **`Main.java`:** Añadir una opción en el menú principal para pedir el texto al usuario y mostrar los resultados o un mensaje si no hay coincidencias.
- **`BibliotecaTest.java`:** Añadir pruebas unitarias para coincidencia exacta, parcial, mayúsculas/minúsculas y búsqueda sin resultados.