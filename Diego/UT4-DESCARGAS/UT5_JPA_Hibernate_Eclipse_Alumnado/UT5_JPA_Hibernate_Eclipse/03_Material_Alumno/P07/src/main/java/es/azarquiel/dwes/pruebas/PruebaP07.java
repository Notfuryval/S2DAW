package es.azarquiel.dwes.pruebas;

import es.azarquiel.dwes.modelo.Libro;
import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;


public class PruebaP07 {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = JPAUtil.crearFactoria();
             EntityManager em = emf.createEntityManager()) {
            List<Libro> libros = em.createQuery(
                    "select l from Libro l order by l.titulo, l.id", Libro.class)
                    .getResultList();
            System.out.println("Tamaño del listado: " + libros.size());
            // P07, pasos 2 y 3. Añade filtro, recuento y prueba sin coincidencias.
        }
    }


}
