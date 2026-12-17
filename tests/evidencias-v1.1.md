# Evidencias de pruebas — v1.1 (Búsqueda por título)

## Casos probados en BibliotecaTest
- Búsqueda parcial e insensible a mayúsculas/minúsculas (`"quijote"` encuentra `"El Quijote"` y `"quijote moderno"`).
- Búsqueda por título exacto (`"Libro B"` devuelve el libro esperado y su ID).
- Búsqueda sin coincidencias (`"NoExiste123"` devuelve una lista vacía).
- Rechazo de búsqueda con texto vacío o solo espacios (`"   "` lanza `IllegalArgumentException`).

## Resultado de ejecución
- Compilación sin errores con `javac -encoding UTF-8`.
- Ejecución con `java -cp out BibliotecaTest`: 14 pruebas superadas (10 iniciales + 4 nuevas de búsqueda por título).