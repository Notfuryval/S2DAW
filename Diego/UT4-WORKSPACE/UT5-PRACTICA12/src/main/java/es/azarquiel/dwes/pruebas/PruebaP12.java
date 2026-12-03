package es.azarquiel.dwes.pruebas;

import es.azarquiel.dwes.modelo.Libro;
import es.azarquiel.dwes.util.JPAUtil;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;
import es.azarquiel.dwes.dao.LibroDAOJpa;

public class PruebaP12 {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = JPAUtil.crearFactoria()) {
            LibroDAOJpa dao = new LibroDAOJpa(emf);
            List<Libro> deAutor = dao.findByAutor(2L);
            List<Libro> deCategoria = dao.findByCategoria("Tecnología");
            deAutor.forEach(libro -> System.out.println("Autor: " + libro.getTitulo()));
            deCategoria.forEach(libro -> System.out.println("Categoría: " + libro.getTitulo()));
            System.out.println("Categoría inexistente: " + dao.findByCategoria("Inexistente").size());
        }
    }


}
