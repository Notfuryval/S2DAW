package es.azarquiel.dwes.pruebas;

import es.azarquiel.dwes.modelo.Libro;
import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;


public class PruebaP05 {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = JPAUtil.crearFactoria()) {
            try (EntityManager em = emf.createEntityManager()) {
                Libro libro = em.find(Libro.class, 1L);
                // P05, pasos 1 y 2. Compara referencias y prueba el cambio local.
            }
            // P05, paso 3. Usa otro gestor y revierte el cambio tras flush.
            verificarSemilla(emf);
        }
    }

    private static void verificarSemilla(EntityManagerFactory emf) {
        try (EntityManager em = emf.createEntityManager()) {
            System.out.println("Título visible desde otra unidad de trabajo: "
                    + em.find(Libro.class, 1L).getTitulo());
        }
    }

}
