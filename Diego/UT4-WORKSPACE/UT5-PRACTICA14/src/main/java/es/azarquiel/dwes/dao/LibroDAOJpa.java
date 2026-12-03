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
        try (EntityManager em = emf.createEntityManager()) {
            Transacciones.ejecutar(em, gestionado -> {
                copiar(gestionado, libro, libro);
                gestionado.persist(libro);
                return null;
            });
            return libro.getId();
        } catch (RuntimeException error) {
            throw ConflictoDatosException.traducir(error);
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
        } catch (RuntimeException error) {
            throw ConflictoDatosException.traducir(error);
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
        } catch (RuntimeException error) {
            throw ConflictoDatosException.traducir(error);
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
