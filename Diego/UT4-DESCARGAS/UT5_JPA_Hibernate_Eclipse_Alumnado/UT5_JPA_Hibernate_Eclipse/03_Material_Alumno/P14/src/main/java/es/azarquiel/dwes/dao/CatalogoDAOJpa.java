package es.azarquiel.dwes.dao;

import es.azarquiel.dwes.modelo.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;

public class CatalogoDAOJpa implements CatalogoDAO {
    private final EntityManagerFactory emf;

    public CatalogoDAOJpa(EntityManagerFactory emf) {
        this.emf = emf;
    }

    @Override
    public List<Autor> findAutores() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("select a from Autor a order by a.nombre", Autor.class)
                    .getResultList();
        }
    }

    @Override
    public List<Categoria> findCategorias() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("select c from Categoria c order by c.nombre", Categoria.class)
                    .getResultList();
        }
    }
}
