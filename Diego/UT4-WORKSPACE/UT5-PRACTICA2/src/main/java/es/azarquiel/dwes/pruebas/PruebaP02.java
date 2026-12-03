package es.azarquiel.dwes.pruebas;

import es.azarquiel.dwes.modelo.Libro;
import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;


public class PruebaP02 {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = JPAUtil.crearFactoria();
             EntityManager em = emf.createEntityManager()) {
            Libro libro = em.find(Libro.class, 1L);
            if (libro == null) {
                throw new IllegalStateException("Ejecuta el script de datos de laboratorio");
            }
            System.out.println(libro.getId() + " | " + libro.getTitulo()
                    + " | " + libro.getPrecio());
        }
    }


}
