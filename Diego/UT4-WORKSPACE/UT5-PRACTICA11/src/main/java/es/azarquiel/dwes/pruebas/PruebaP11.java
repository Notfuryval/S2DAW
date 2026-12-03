package es.azarquiel.dwes.pruebas;

import es.azarquiel.dwes.modelo.Libro;
import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;
import es.azarquiel.dwes.dao.LibroDAOJpa;

public class PruebaP11 {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = JPAUtil.crearFactoria();
             EntityManager em = emf.createEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            try {
                // P11, pasos 2 y 3. Compara las dos escrituras y recarga.
            } finally {
                if (tx.isActive()) {
                    tx.rollback();
                }
            }
            // P11, paso 4. Comprueba la FK desde otro gestor.
        }
    }


}
