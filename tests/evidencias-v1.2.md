# Evidencias de pruebas — v1.2 (Género literario)

## Ejecución de pruebas unitarias
- Comando de compilación:
  `javac -encoding UTF-8 -d out src\main\java\biblioteca\*.java tests\BibliotecaTest.java`
- Comando de ejecución:
  `java -cp out BibliotecaTest`

## Casos comprobados en `BibliotecaTest`
- Alta de libros con género literario válido y comprobación de `libro.genero()`.
- Rechazo de género vacío o con solo espacios (`IllegalArgumentException`).
- Conservación del género literario al listar libros (`listar()`) y al buscar por título (`buscarPorTitulo()`).
- Compatibilidad de las pruebas anteriores de alta, préstamos, devoluciones, eliminaciones y búsquedas.

## Resultado
- Compilación correcta sin errores.
- Todas las pruebas de `BibliotecaTest` superadas (`PASS`).