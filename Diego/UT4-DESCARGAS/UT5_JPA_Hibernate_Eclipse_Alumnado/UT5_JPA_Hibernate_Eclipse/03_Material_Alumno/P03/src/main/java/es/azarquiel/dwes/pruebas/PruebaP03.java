package es.azarquiel.dwes.pruebas;

import es.azarquiel.dwes.modelo.Libro;
import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;


public class PruebaP03 {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = JPAUtil.crearFactoria()) {
            Libro nuevo = DatosPrueba.nuevo("Primera inserción JPA");
            // P03, pasos 2 y 3. Usa dos gestores y consulta el ID que recibe nuevo.
        }
    }


}
