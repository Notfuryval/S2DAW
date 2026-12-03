package es.azarquiel.dwes.dao;

import es.azarquiel.dwes.modelo.*;
import es.azarquiel.dwes.util.Transacciones;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;
import java.util.Locale;

public class LibroDAOJpa implements LibroDAO {
    private static final String BASE = "select l from Libro l join fetch l.autor join fetch l.categoria";
    private final EntityManagerFactory emf;

    public LibroDAOJpa(EntityManagerFactory emf) {
        this.emf = emf;
    }

    @Override
    public List<Libro> findAll() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(BASE + " order by l.titulo, l.id", Libro.class)
                    .getResultList();
        }
    }

    @Override
    public Libro findById(long id) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(BASE + " where l.id = :id", Libro.class)
                    .setParameter("id", id).getSingleResultOrNull();
        }
    }

    @Override
    public Long insert(Libro libro) {
        try (EntityManager em = emf.createEntityManager()) {
            Transacciones.ejecutar(em, gestionado -> {
                copiar(gestionado, libro, libro);
                gestionado.persist(libro);
                return null;
            });
            return libro.getId();
        }
    }

    @Override
    public boolean update(Libro libro) {
        try (EntityManager em = emf.createEntityManager()) {
            return Transacciones.ejecutar(em, gestionado -> {
                Libro actual = gestionado.find(Libro.class, libro.getId());
                if (actual == null) {
                    return false;
                }
                copiar(gestionado, libro, actual);
                return true;
            });
        }
    }

    @Override
    public boolean delete(long id) {
        try (EntityManager em = emf.createEntityManager()) {
            return Transacciones.ejecutar(em, gestionado -> {
                Libro actual = gestionado.find(Libro.class, id);
                if (actual == null) {
                    return false;
                }
                gestionado.remove(actual);
                return true;
            });
        }
    }

    @Override
    public List<Libro> buscar(String texto) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(BASE + " where lower(l.titulo) like :patron order by l.titulo, l.id",
                    Libro.class).setParameter("patron", "%" + texto.toLowerCase(Locale.ROOT) + "%")
                    .getResultList();
        }
    }

    public List<Libro> findByAutor(long autorId) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(BASE + " where l.autor.id = :autorId order by l.titulo, l.id",
                    Libro.class).setParameter("autorId", autorId).getResultList();
        }
    }

    public List<Libro> findByCategoria(String nombre) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(BASE + " where l.categoria.nombre = :nombre order by l.titulo, l.id",
                    Libro.class).setParameter("nombre", nombre).getResultList();
        }
    }

    private void copiar(EntityManager em, Libro origen, Libro destino) {
        destino.setTitulo(origen.getTitulo());
        destino.setIsbn(origen.getIsbn());
        destino.setAnio(origen.getAnio());
        destino.setPrecio(origen.getPrecio());
        destino.setSinopsis(origen.getSinopsis());
        destino.setImagen(origen.getImagen());
        destino.setAutor(em.getReference(Autor.class, origen.getAutor().getId()));
        destino.setCategoria(em.getReference(Categoria.class, origen.getCategoria().getId()));
    }
}
