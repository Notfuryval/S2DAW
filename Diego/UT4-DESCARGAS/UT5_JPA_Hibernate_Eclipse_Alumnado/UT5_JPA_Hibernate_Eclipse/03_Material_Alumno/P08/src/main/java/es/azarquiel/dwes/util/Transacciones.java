package es.azarquiel.dwes.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public final class Transacciones {
    private Transacciones() {
    }

    @FunctionalInterface
    public interface Operacion<T> {
        T ejecutar(EntityManager em);
    }

    // El llamador abre y cierra el EntityManager.
    public static <T> T ejecutar(EntityManager em, Operacion<T> operacion) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            T resultado = operacion.ejecutar(em);
            tx.commit();
            return resultado;
        } catch (RuntimeException error) {
            try {
                if (tx.isActive()) {
                    tx.rollback();
                }
            } catch (RuntimeException falloRollback) {
                error.addSuppressed(falloRollback);
            }
            throw error;
        }
    }
}
