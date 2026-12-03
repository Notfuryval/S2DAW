package es.azarquiel.dwes.pruebas;

import es.azarquiel.dwes.modelo.Libro;
import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;
import es.azarquiel.dwes.dao.LibroDAOJpa;

public class PruebaP09 {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = JPAUtil.crearFactoria();
             EntityManager em = emf.createEntityManager()) {
            Libro libro = DatosPrueba.nuevo("Con autor asociado");
            LibroDAOJpa dao = new LibroDAOJpa(emf);
            // P09, pasos 2 y 3. Busca el autor, guarda, lee y borra el temporal.
        }
    }


}
