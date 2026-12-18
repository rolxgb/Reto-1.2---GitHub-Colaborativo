package biblioteca;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Lógica de negocio del catálogo y los préstamos. */
public class Biblioteca {
    private final Map<Integer, Libro> libros = new LinkedHashMap<>();
    private int siguienteId = 1;

    public Libro agregar(String titulo, String autor, String genero) {
        Libro libro = new Libro(siguienteId, validar(titulo), validar(autor), validar(genero), null);
        libros.put(siguienteId++, libro);
        return libro;
    }

    public List<Libro> listar() {
        return new ArrayList<>(libros.values());
    }

    public List<Libro> buscarPorTitulo(String texto) {
        String criterio = validar(texto).toLowerCase();
        List<Libro> resultados = new ArrayList<>();
        for (Libro libro : libros.values()) {
            if (libro.titulo().toLowerCase().contains(criterio)) {
                resultados.add(libro);
            }
        }
        return resultados;
    }

    public boolean prestar(int id, String persona) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), libro.genero(), validar(persona)));
        return true;
    }

    public boolean devolver(int id) {
        Libro libro = libros.get(id);
        if (libro == null || libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), libro.genero(), null));
        return true;
    }

    public boolean eliminar(int id) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.remove(id);
        return true;
    }

    public int contarTotal() {
        return libros.size();
    }

    public int contarDisponibles() {
        int disponibles = 0;
        for (Libro libro : libros.values()) {
            if (libro.disponible()) {
                disponibles++;
            }
        }
        return disponibles;
    }

    public int contarPrestados() {
        return contarTotal() - contarDisponibles();
    }

    private static String validar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto no puede estar vacío.");
        }
        return texto.strip();
    }
}