package es.azarquiel.dwes.dao;

import es.azarquiel.dwes.modelo.*;
import es.azarquiel.dwes.util.Transacciones;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.math.BigDecimal;
import java.util.List;

public class OrdenDAOJpa implements OrdenDAO {
    private static final String BASE = "select o from Orden o";
    private final EntityManagerFactory emf;

    public OrdenDAOJpa(EntityManagerFactory emf) {
        this.emf = emf;
    }

    @Override
    public List<Orden> findAll() {
        throw new UnsupportedOperationException("TODO implementar findAll");
    }

    @Override
    public Orden findById(long id) {
        throw new UnsupportedOperationException("TODO implementar findById");
    }

    @Override
    public Long insert(String descripcion, BigDecimal importe, long tallerId) {
        throw new UnsupportedOperationException("TODO implementar insert");
    }

    @Override
    public boolean update(long id, String descripcion, BigDecimal importe) {
        throw new UnsupportedOperationException("TODO implementar update");
    }

    @Override
    public boolean delete(long id) {
        throw new UnsupportedOperationException("TODO implementar delete");
    }

    @Override
    public List<Taller> findTalleres() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("select t from Taller t order by t.nombre", Taller.class)
                    .getResultList();
        }
    }
}
