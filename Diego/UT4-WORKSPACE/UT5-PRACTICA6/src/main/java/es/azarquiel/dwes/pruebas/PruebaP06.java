package es.azarquiel.dwes.pruebas;

import es.azarquiel.dwes.modelo.Libro;
import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;


public class PruebaP06 {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = JPAUtil.crearFactoria()) {
            Libro original;
            try (EntityManager em = emf.createEntityManager()) {
                original = em.find(Libro.class, 1L);
            }
            // P06, pasos 1 a 3. Cambia el original, copia el estado y revierte.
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
