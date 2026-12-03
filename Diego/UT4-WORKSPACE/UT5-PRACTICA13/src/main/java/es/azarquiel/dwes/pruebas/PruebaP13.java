package es.azarquiel.dwes.pruebas;

import es.azarquiel.dwes.modelo.Libro;
import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;


public class PruebaP13 {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = JPAUtil.crearFactoria()) {
            observarFuera(emf);
            compararConsultas(emf);
            demostrarCascada(emf);
        }
    }


    private static void observarFuera(EntityManagerFactory emf) {
        throw new UnsupportedOperationException("TODO comprobar isLoaded y acceder tras cerrar");
    }

    private static void compararConsultas(EntityManagerFactory emf) {
        throw new UnsupportedOperationException("TODO comparar el listado y el fetch join con contextos nuevos");
    }
    private static void demostrarCascada(EntityManagerFactory emf) {
        try (EntityManager em = emf.createEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            try {
                var titulo = new es.azarquiel.dwes.modelo.TituloDemo();
                titulo.setNombre("Préstamo de laboratorio");
                var ejemplar = new es.azarquiel.dwes.modelo.Ejemplar();
                ejemplar.setCodigo("DEMO");
                titulo.agregar(ejemplar);
                em.persist(titulo);
                em.flush();
                Long id = ejemplar.getId();
                // Una secuencia puede dar ID antes de que exista la fila.
                Long filas = em.createQuery(
                        "select count(e) from Ejemplar e where e.id = :id", Long.class)
                        .setParameter("id", id).getSingleResult();
                System.out.println("Ejemplar insertado por cascada: " + (filas == 1L));
                titulo.retirar(ejemplar);
                em.flush();
                em.clear();
                System.out.println("Ejemplar tras quitarlo: "
                        + em.find(es.azarquiel.dwes.modelo.Ejemplar.class, id));
            } finally {
                if (tx.isActive()) {
                    tx.rollback();
                }
            }
        }
    }
}
