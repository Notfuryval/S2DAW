package es.azarquiel.dwes.pruebas;

import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.*;


public class PruebaP01 {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = JPAUtil.crearFactoria();
             EntityManager em = emf.createEntityManager()) {
            // P01, paso 5. Ejecuta la consulta y muestra el valor obtenido.
        }
    }


}
