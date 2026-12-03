package es.azarquiel.dwes.pruebas;

import es.azarquiel.dwes.modelo.Libro;
import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;


public class PruebaP04 {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = JPAUtil.crearFactoria();
             EntityManager em = emf.createEntityManager()) {
            Libro temporal = DatosPrueba.nuevo("Cambios en transacción");
            // P04, pasos 1 y 2. Escribe y comprueba la edición y el borrado.
            // P04, pasos 3 y 4. Provoca el duplicado y comprueba la reversión.
        }
    }


    private static boolean esIsbnDuplicado(PersistenceException error) {
        for (Throwable causa = error; causa != null; causa = causa.getCause()) {
            if (causa instanceof java.sql.SQLException sql
                    && (sql.getErrorCode() == 1 || sql.getErrorCode() == 23505)
                    && sql.getMessage() != null
                    && sql.getMessage().toUpperCase(java.util.Locale.ROOT)
                          .contains("UK_UT5_LIBRO_ISBN")) {
                return true;
            }
        }
        return false;
    }

    private static void escribir(EntityManager em, Runnable operacion) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            operacion.run();
            tx.commit();
        } catch (RuntimeException error) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw error;
        }
    }

}
