package es.azarquiel.dwes.dao;

import es.azarquiel.dwes.modelo.Libro;
import java.util.List;

public interface LibroDAO {
    List<Libro> findAll();
    Libro findById(long id);
    Long insert(Libro libro);
    boolean update(Libro libro);
    boolean delete(long id);
    List<Libro> buscar(String texto);
}
