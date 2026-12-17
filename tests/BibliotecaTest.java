import biblioteca.Biblioteca;
import biblioteca.Libro;

public class BibliotecaTest {
    private static int pruebas = 0;

    private static void comprobar(boolean condicion, String nombre) {
        if (!condicion) throw new AssertionError(nombre);
        pruebas++;
        System.out.println("PASS: " + nombre);
    }

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        Libro a = b.agregar("Libro A", "Autor A", "Novela");
        Libro c = b.agregar("Libro B", "Autor B", "Fantasía");
        comprobar(a.id() != c.id() && b.listar().size() == 2, "Alta e identificadores únicos");
        comprobar(a.disponible(), "Disponibilidad inicial");
        comprobar(b.prestar(a.id(), "Ana") && !b.listar().get(0).disponible(), "Préstamo");
        comprobar(!b.prestar(a.id(), "Luis"), "Rechazar préstamo duplicado");
        comprobar(!b.eliminar(a.id()), "No eliminar un libro prestado");
        comprobar(b.devolver(a.id()) && b.listar().get(0).disponible(), "Devolución");
        comprobar(!b.devolver(a.id()), "Rechazar devolución duplicada");
        comprobar(b.eliminar(a.id()) && b.listar().size() == 1, "Eliminar libro disponible");
        comprobar(!b.prestar(999, "Ana") && !b.devolver(999) && !b.eliminar(999), "ID inexistente");
        boolean invalido = false;
        try { b.agregar(" ", "Autor", "Ficción"); } catch (IllegalArgumentException ex) { invalido = true; }
        comprobar(invalido && b.listar().size() == 1, "Validación de título vacío");

        // Pruebas de búsqueda por título (Issue #3)
        b.agregar("El Quijote", "Cervantes", "Clásico");
        b.agregar("quijote moderno", "Autor C", "Drama");
        comprobar(b.buscarPorTitulo("quijote").size() == 2, "Búsqueda parcial e insensible a mayúsculas");
        comprobar(b.buscarPorTitulo("Libro B").size() == 1 && b.buscarPorTitulo("Libro B").get(0).id() == c.id(), "Búsqueda por título exacto");
        comprobar(b.buscarPorTitulo("NoExiste123").isEmpty(), "Búsqueda sin coincidencias");

        boolean busquedaVaciaInvalida = false;
        try { b.buscarPorTitulo("   "); } catch (IllegalArgumentException ex) { busquedaVaciaInvalida = true; }
        comprobar(busquedaVaciaInvalida, "Rechazar búsqueda con texto vacío");

        // Pruebas de género literario (Issue #10)
        Libro d = b.agregar("Dune", "Frank Herbert", "Ciencia ficción");
        comprobar("Ciencia ficción".equals(d.genero()), "Alta con género literario válido");

        boolean generoVacioInvalido = false;
        try { b.agregar("Libro Sin Género", "Autor D", "   "); } catch (IllegalArgumentException ex) { generoVacioInvalido = true; }
        comprobar(generoVacioInvalido, "Rechazar género vacío o en blanco");

        comprobar("Fantasía".equals(b.listar().get(0).genero()), "Conservación del género en listar()");
        comprobar(
            !b.buscarPorTitulo("Dune").isEmpty() && "Ciencia ficción".equals(b.buscarPorTitulo("Dune").get(0).genero()),
            "Conservación del género en buscarPorTitulo()"
        );

        System.out.println(pruebas + " pruebas superadas.");
    }
}