package es.azarquiel.dwes.pruebas;

import es.azarquiel.dwes.modelo.Libro;
import java.math.BigDecimal;
import java.util.UUID;

final class DatosPrueba {
    private DatosPrueba() {
    }

    static Libro nuevo(String titulo) {
        Libro libro = new Libro();
        libro.setTitulo(titulo);
        libro.setIsbn("LAB-" + UUID.randomUUID().toString().replace("-", "").substring(0, 16));
        libro.setAnio(2026);
        libro.setPrecio(new BigDecimal("19.90"));
        libro.setAutorId(1L);
        libro.setCategoriaId(1L);
        return libro;
    }
}
