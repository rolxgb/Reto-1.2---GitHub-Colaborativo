package biblioteca;

/** Modelo inmutable de un libro del catálogo. */
public record Libro(int id, String titulo, String autor, String genero, String prestatario) {
    public Libro {
        if (genero == null || genero.isBlank()) {
            throw new IllegalArgumentException("El género no puede estar vacío.");
        }
        genero = genero.trim();
    }

    public boolean disponible() {
        return prestatario == null;
    }
}