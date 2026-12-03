package es.azarquiel.dwes.dao;

import es.azarquiel.dwes.modelo.*;
import es.azarquiel.dwes.util.Transacciones;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;
import java.util.Locale;

public class LibroDAOJpa implements LibroDAO {
    private static final String BASE = "select l from Libro l";
    private final EntityManagerFactory emf;

    public LibroDAOJpa(EntityManagerFactory emf) {
        this.emf = emf;
    }

    @Override
    public List<Libro> findAll() {
        throw new UnsupportedOperationException("TODO implementar findAll");
    }

    @Override
    public Libro findById(long id) {
        throw new UnsupportedOperationException("TODO implementar findById");
    }

    @Override
    public Long insert(Libro libro) {
        throw new UnsupportedOperationException("TODO implementar insert");
    }

    @Override
    public boolean update(Libro libro) {
        throw new UnsupportedOperationException("TODO implementar update");
    }

    @Override
    public boolean delete(long id) {
        throw new UnsupportedOperationException("TODO implementar delete");
    }

    @Override
    public List<Libro> buscar(String texto) {
        throw new UnsupportedOperationException("TODO implementar buscar");
    }

    private void copiar(EntityManager em, Libro origen, Libro destino) {
        destino.setTitulo(origen.getTitulo());
        destino.setIsbn(origen.getIsbn());
        destino.setAnio(origen.getAnio());
        destino.setPrecio(origen.getPrecio());
        destino.setSinopsis(origen.getSinopsis());
        destino.setImagen(origen.getImagen());
        destino.setAutorId(origen.getAutorId());
        destino.setCategoriaId(origen.getCategoriaId());
    }
}
